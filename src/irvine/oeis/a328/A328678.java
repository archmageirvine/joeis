package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A328678 Number of strict, pairwise indivisible, relatively prime integer partitions of n.
 * @author Gregory Morse
 */
public class A328678 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A328678() {
    super(1, false, p -> {
      int g = 0;
      for (int i = 0; i < p.length; ++i) {
        g = Functions.GCD.i(g, p[i]);
        for (int j = i + 1; j < p.length; ++j) {
          if (p[i] % p[j] == 0) {
            return false;
          }
        }
      }
      return g == 1;
    });
  }
}
