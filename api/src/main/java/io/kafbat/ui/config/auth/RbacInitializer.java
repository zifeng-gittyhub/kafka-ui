package io.kafbat.ui.config.auth;

import io.kafbat.ui.service.rbac.DynamicRbacService;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/**
 * Initializes the dynamic RBAC store from the static configuration on startup.
 *
 * If nobody ever calls the dynamic RBAC API, behaviour remains exactly as today.
 */
@Component
public class RbacInitializer {

  private static final Logger log = LoggerFactory.getLogger(RbacInitializer.class);

  private final RoleBasedAccessControlProperties rbacProperties;
  private final DynamicRbacService dynamicRbacService;

  public RbacInitializer(RoleBasedAccessControlProperties rbacProperties,
                         DynamicRbacService dynamicRbacService) {
    this.rbacProperties = rbacProperties;
    this.dynamicRbacService = dynamicRbacService;
  }

  @PostConstruct
  public void init() {
    log.info("Initializing DynamicRbacService from static RBAC configuration");
    dynamicRbacService.replaceRoles(rbacProperties.getRoles());
  }
}
