package eu.zavadil.java.util;

import java.util.List;

public class EmailUtils {

	public static boolean isValidEmail(String email) {
		if (StringUtils.isBlank(email)) return false;
		return email.matches("^[a-zA-Z0-9!#$%&'*+/=?^_`{|}~.-]{1,64}@[a-zA-Z0-9-]+(\\.[a-zA-Z0-9-]+)*\\.[a-zA-Z]{2,}$");
	}

	public static String extractDomain(String email) {
		List<String> list = StringUtils.safeSplit(email, "@");
		if (list.size() != 2) return "";
		return list.get(1);
	}
}
