/*
 * Copyright (C) 2007-2023 - LINAGORA
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Affero General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */
package org.linagora.linshare.ldap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class LdapGroupObjectTest {

	@Test
	void removePrefixShouldKeepANameShorterThanThePrefix() {
		LdapGroupObject group = new LdapGroupObject();
		group.setName("sales");
		group.setPrefix("workgroup-");
		assertEquals("sales", group.removePrefix().getName());
	}

	@Test
	void removePrefixShouldRemoveThePrefix() {
		LdapGroupObject group = new LdapGroupObject();
		group.setName("workgroup-sales");
		group.setPrefix("workgroup-");
		assertEquals("sales", group.removePrefix().getName());
	}
}
