package io.kafbat.ui.controller.internal;

import io.kafbat.ui.model.rbac.Role;
import io.kafbat.ui.service.rbac.DynamicRbacService;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Internal API to update RBAC roles at runtime.
 *
 * IMPORTANT:
 * - Do NOT expose this publicly.
 * - Restrict via network or security config to only your ABAC/infra services.
 */
@RestController
@RequestMapping("/internal/rbac")
public class RbacAdminController {

  private static final Logger log = LoggerFactory.getLogger(RbacAdminController.class);

  private final DynamicRbacService dynamicRbacService;

  public RbacAdminController(DynamicRbacService dynamicRbacService) {
    this.dynamicRbacService = dynamicRbacService;
  }

  @PostMapping("/roles")
  public ResponseEntity<Void> replaceRoles(@RequestBody List<Role> roles) {
    int size = (roles != null ? roles.size() : 0);
    log.info("Replacing RBAC roles via /internal/rbac/roles; size={}", size);
    dynamicRbacService.replaceRoles(roles);
    return ResponseEntity.noContent().build();
  }
}
