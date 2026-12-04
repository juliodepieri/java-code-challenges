package br.com.jdp.array;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

public class ContainsDuplicateIITest {
    @Test
    void case1() {
        Assertions.assertThat(ContainsDuplicateII.containsNearbyDuplicate(null, 0)).isFalse();
    }

    @Test
    void case2() {
        Assertions.assertThat(ContainsDuplicateII.containsNearbyDuplicate(new int[] {1,2,3,1}, 3)).isTrue();
    }

    @Test
    void case3() {
        Assertions.assertThat(ContainsDuplicateII.containsNearbyDuplicate(new int[] {1,0,1,1}, 1)).isTrue();
    }

    @Test
    void case4() {
        Assertions.assertThat(ContainsDuplicateII.containsNearbyDuplicate(new int[] {1,2,3,1,1,3}, 2)).isTrue();
    }
}
