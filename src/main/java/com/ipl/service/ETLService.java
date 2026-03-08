package com.ipl.service;

import com.ipl.model.Match;
import com.ipl.repository.MatchRepository;

import java.util.List;

public class ETLService {

	private final MatchRepository repository = new MatchRepository();
	private final DuplicateRemovalService duplicateService = new DuplicateRemovalService();
	private final NameNormalizationService normalizationService = new NameNormalizationService();
	private final NumericValidationService numericService = new NumericValidationService();
	private final DateStandardizationService dateService = new DateStandardizationService();
	private final TeamCodeMappingService teamCodeService = new TeamCodeMappingService();
	private final StatusValidationService statusService = new StatusValidationService();
	private final InvalidRecordService invalidService = new InvalidRecordService();
	private final DerivedFieldService derivedService = new DerivedFieldService();
	private final AggregationService aggregationService = new AggregationService();
	private final CategorizationService categorizationService = new CategorizationService();

	public void runETL() {

		// 1️⃣ Extract
		List<Match> rawMatches = repository.fetchAllMatches();
		System.out.println("Raw Records: " + rawMatches.size());

		// 2️⃣ Remove Duplicates
		List<Match> uniqueMatches = duplicateService.removeDuplicates(rawMatches);
		System.out.println("After Duplicate Removal: " + uniqueMatches.size());

		// 3️⃣ Transformations
		numericService.validate(uniqueMatches);
		dateService.standardizeDates(uniqueMatches);
		teamCodeService.mapTeamCodes(uniqueMatches);
		statusService.validateStatus(uniqueMatches);
		derivedService.computeDerivedFields(uniqueMatches);
		normalizationService.normalize(uniqueMatches);

		// 4️⃣ Invalid Record Filtering
		List<Match> validMatches = invalidService.filterValidRecords(uniqueMatches);

		System.out.println("Valid Records: " + validMatches.size());
		System.out.println("Invalid Records: " + invalidService.getInvalidRecords().size());

		// 5️⃣ Categorization
		categorizationService.categorize(validMatches);

		// 6️⃣ Load
		repository.clearCleanedTable();
		repository.saveCleanedMatches(validMatches);

		System.out.println("Cleaned data saved.");

		// 7️⃣ Aggregations

		System.out.println("\n📊 Matches Per Season:");
		aggregationService.getMatchesPerSeason(validMatches)
				.forEach((year, count) -> System.out.println(year + " → " + count));

		System.out.println("\n🏆 Wins Per Team:");
		aggregationService.getWinsPerTeam(validMatches)
				.forEach((team, wins) -> System.out.println(team + " → " + wins));

		System.out.println("\n🔥 Wins By Type:");
		aggregationService.getWinsByType(validMatches)
				.forEach((type, count) -> System.out.println(type + " → " + count));
	}
}