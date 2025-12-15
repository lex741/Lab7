package workshop.task_2_1;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Created by olenasyrota on 6/28/16.
 */
public class DeveloperService {

    public static List<String> getLanguages(List<Developer> team) {
        if (team == null) {
            return java.util.Collections.emptyList();
        }

        return team.stream()
                .map(Developer::getLanguages)
                .flatMap(java.util.Set::stream)
                .distinct()
                .collect(Collectors.toList());
    }


}
