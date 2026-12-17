package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A328871 Number of integer partitions of n whose distinct parts are pairwise indivisible (stable) and pairwise non-relatively prime (intersecting).
 * @author Gregory Morse
 */
public class A328871 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A328871() {
    super(0, true, p -> {
      for (int i = 0; i < p.length; ++i) {
        for (int j = i + 1; j < p.length; ++j) {
          if (p[i] != p[j] && (p[i] % p[j] == 0 || Functions.GCD.i(p[i], p[j]) == 1)) {
            return false;
          }
        }
      }
      return true;
    });
  }
}
