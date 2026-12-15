package ex2;

import java.util.Properties;

public class Configuration {
	public int interval;
	public int duration;
	public int departure;

	public void load(Properties props) throws ConfigurationException {
		interval = parsePositiveInt(props, "interval", "monitor interval", "monitor interval");

		duration = parsePositiveInt(props, "duration", "duration", "duration");
		validateDivisibleByInterval(duration, "duration");

		departure = parsePositiveInt(props, "departure", "departure offset", "departure");
		validateDivisibleByInterval(departure, "departure");
	}

	private int parsePositiveInt(Properties props, String key, String missingLabel, String ruleLabel)
			throws ConfigurationException {
		String valueString = props.getProperty(key);
		if (valueString == null) {
			throw new ConfigurationException(missingLabel);
		}

		int value = Integer.parseInt(valueString);
		if (value <= 0) {
			throw new ConfigurationException(ruleLabel + " > 0");
		}
		return value;
	}

	private void validateDivisibleByInterval(int value, String propertyName) throws ConfigurationException {
		if ((value % interval) != 0) {
			throw new ConfigurationException(propertyName + " % interval");
		}
	}
}