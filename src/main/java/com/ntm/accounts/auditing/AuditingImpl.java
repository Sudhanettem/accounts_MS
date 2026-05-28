package com.ntm.accounts.auditing;

import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component("auditingAwareImpl")
public class AuditingImpl implements AuditorAware {
    @Override
    public Optional getCurrentAuditor() {
        return Optional.of("Accounts_MS");
    }
}
