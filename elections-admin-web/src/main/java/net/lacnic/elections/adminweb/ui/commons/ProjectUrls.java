package net.lacnic.elections.adminweb.ui.commons;

import org.apache.wicket.request.cycle.RequestCycle;

public final class ProjectUrls {

	public static final String SOURCE_CODE = "https://github.com/LACNIC/elections-open-source";
	public static final String CONTACT = "mailto:desarrollo@lacnic.net";

	private static final String DOCUMENTATION_SITE = "https://ghwww.labs.lacnic.net/elections-open-source/";

	private ProjectUrls() {
	}

	public static String documentation() {
		return DOCUMENTATION_SITE;
	}

	public static String installationGuide() {
		return DOCUMENTATION_SITE + "manual.html";
	}

	public static String servicesDocumentation() {
		return DOCUMENTATION_SITE + "services.html";
	}

	public static String releaseNotes() {
		return DOCUMENTATION_SITE + "release-notes.html";
	}

	public static String license() {
		return RequestCycle.get().getUrlRenderer().renderContextRelativeUrl("docs/LICENSE.txt");
	}
}
