package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A328676 Number of relatively prime integer partitions of n whose distinct parts are pairwise indivisible.
 * @author Gregory Morse
 */
public class A328676 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A328676() {
    super(1, false, p -> {
      int g = 0;
      for (int i = 0; i < p.length; ++i) {
        g = Functions.GCD.i(g, p[i]);
        for (int j = i + 1; j < p.length; ++j) {
          if (p[i] != p[j] && p[i] % p[j] == 0) {
            return false;
          }
        }
      }
      return g == 1;
    });
  }
}
