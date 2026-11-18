package pkmn.decks.deckmanager.annotations;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class MaxDuplicatesValidator implements ConstraintValidator<MaxDuplicates, List<?>> {

    private int maxDuplicates;

    @Override
    public void initialize(MaxDuplicates constraintAnnotation) {
        this.maxDuplicates = constraintAnnotation.value();
    }

    @Override
    public boolean isValid(List<?> list, ConstraintValidatorContext context) {
        if (list == null || list.isEmpty()) {
            return true;
        }

        Map<Object, Long> frequencyMap = list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return frequencyMap.values().stream()
                .noneMatch(count -> count > maxDuplicates);
    }
}