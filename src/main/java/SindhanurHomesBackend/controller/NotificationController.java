
package SindhanurHomesBackend.controller;

import SindhanurHomesBackend.entity.Notification;
import SindhanurHomesBackend.entity.User;
import SindhanurHomesBackend.repository.UserRepository;
import SindhanurHomesBackend.service.NotificationService;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@CrossOrigin(origins = "*")
public class NotificationController {

    private final NotificationService notificationService;
    private final UserRepository userRepository;

    public NotificationController(
            NotificationService notificationService,
            UserRepository userRepository) {
        this.notificationService = notificationService;
        this.userRepository = userRepository;
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(authority ->
                        authority.getAuthority().equals("ROLE_ADMIN"));
    }

    private User getCurrentUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new IllegalStateException("User not found"));
    }

    @PostMapping
    public ResponseEntity<?> createNotification(
            @RequestBody Notification notification,
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            return ResponseEntity.status(403)
                    .body("Admin access required.");
        }

        if (notification.getUser() == null ||
                notification.getUser().getId() == null) {
            return ResponseEntity.badRequest()
                    .body("User ID is required.");
        }

        notification.setId(null);
        notification.setRead(false);

        return ResponseEntity.ok(
                notificationService.saveNotification(notification));
    }

    @GetMapping
    public ResponseEntity<List<Notification>> getAllNotifications(
            Authentication authentication) {

        if (!isAdmin(authentication)) {
            return ResponseEntity.ok(
                    notificationService.getNotificationsByUser(
                            getCurrentUser(authentication).getId()));
        }

        return ResponseEntity.ok(
                notificationService.getAllNotifications());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<?> getNotificationsByUser(
            @PathVariable Long userId,
            Authentication authentication) {

        User currentUser = getCurrentUser(authentication);

        if (!isAdmin(authentication) &&
                !currentUser.getId().equals(userId)) {
            return ResponseEntity.status(403)
                    .body("Access denied.");
        }

        return ResponseEntity.ok(
                notificationService.getNotificationsByUser(userId));
    }

    @GetMapping("/unread/{userId}")
    public ResponseEntity<?> getUnreadNotifications(
            @PathVariable Long userId,
            Authentication authentication) {

        User currentUser = getCurrentUser(authentication);

        if (!isAdmin(authentication) &&
                !currentUser.getId().equals(userId)) {
            return ResponseEntity.status(403)
                    .body("Access denied.");
        }

        return ResponseEntity.ok(
                notificationService.getUnreadNotifications(userId));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(
            @PathVariable Long id,
            Authentication authentication) {

        Notification notification;

        if (isAdmin(authentication)) {
            notification = notificationService.getNotificationById(id)
                    .orElse(null);
        } else {
            notification = notificationService
                    .getNotificationByIdAndUserId(
                            id, getCurrentUser(authentication).getId())
                    .orElse(null);
        }

        if (notification == null) {
            return ResponseEntity.notFound().build();
        }

        notificationService.markAsRead(notification);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNotification(
            @PathVariable Long id,
            Authentication authentication) {

        Notification notification;

        if (isAdmin(authentication)) {
            notification = notificationService.getNotificationById(id)
                    .orElse(null);
        } else {
            notification = notificationService
                    .getNotificationByIdAndUserId(
                            id, getCurrentUser(authentication).getId())
                    .orElse(null);
        }

        if (notification == null) {
            return ResponseEntity.notFound().build();
        }

        notificationService.deleteNotification(notification);
        return ResponseEntity.noContent().build();
    }
}
