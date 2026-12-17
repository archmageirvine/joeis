package irvine.oeis.a338;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A338315 Number of integer partitions of n with no 1's whose distinct parts are pairwise coprime, where a singleton is not considered coprime unless it is (1).
 * @author Gregory Morse
 */
public class A338315 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A338315() {
    super(0, false, p -> {
      if (p[p.length - 1] == 1 || p[0] == p[p.length - 1]) {
        return false;
      }
      for (int i = 0; i < p.length; ++i) {
        for (int j = i + 1; j < p.length; ++j) {
          if (p[i] != p[j] && (Functions.GCD.i(p[i], p[j]) > 1)) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
