package io.kafbat.ui.service.rbac;

import io.kafbat.ui.model.rbac.Role;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.springframework.stereotype.Service;

/**
 * Holds the current set of RBAC roles in memory and can be updated at runtime.
 *
 * This is intentionally simple: one atomic reference to the current list of roles.
 */
@Service
public class DynamicRbacService {

  private final AtomicReference<List<Role>> rolesRef =
      new AtomicReference<>(Collections.emptyList());

  public List<Role> getRoles() {
    return rolesRef.get();
  }

  public void replaceRoles(List<Role> newRoles) {
    if (newRoles == null) {
      rolesRef.set(Collections.emptyList());
    } else {
      rolesRef.set(Collections.unmodifiableList(newRoles));
    }
  }
}
