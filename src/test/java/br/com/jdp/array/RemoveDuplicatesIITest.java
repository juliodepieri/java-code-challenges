package br.com.jdp.array;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class RemoveDuplicatesIITest {

    @Test
    public void case1() {
        int[] nums = {1, 1, 1, 2, 2, 3};

        RemoveDuplicatesII removeDuplicates = new RemoveDuplicatesII();
        assertThat(removeDuplicates.removeDuplicates(nums)).isEqualTo(5);
        assertThat(nums).startsWith(1, 1, 2, 2, 3);
    }

    @Test
    public void case2() {
        int[] nums = {0, 0, 1, 1, 1, 1, 2, 3, 3};

        RemoveDuplicatesII removeDuplicates = new RemoveDuplicatesII();
        assertThat(removeDuplicates.removeDuplicates(nums)).isEqualTo(7);
        assertThat(nums).startsWith(0, 0, 1, 1, 2, 3, 3);
    }

}
