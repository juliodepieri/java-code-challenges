package br.com.jdp.array;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class MajorityElementTest {

    @Test
    void case1() {
        int[] nums = {3,2,3};
        Assertions.assertThat(MajorityElement.majorityElement(nums)).isEqualTo(3);
    }

    @Test
    void case2() {
        int[] nums = {2,2,1,1,1,2,2,};
        Assertions.assertThat(MajorityElement.majorityElement(nums)).isEqualTo(2);
    }

    @Test
    void case3() {
        int[] nums = {2,2,1,1,1,2,2,4,2};
        Assertions.assertThat(MajorityElement.majorityElement(nums)).isEqualTo(2);
    }
}