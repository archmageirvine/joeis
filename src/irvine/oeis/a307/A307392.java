package irvine.oeis.a307;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A307392 Number of partitions of n with at most one part in the interval [i*(i+1)/2, i+(i*(i+1)/2)] for all nonnegative integers i.
 * @author Gregory Morse
 */
public class A307392 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A307392() {
    super(0, true, p -> {
      for (int i = 1; i < p.length; ++i) {
        if ((Functions.SQRT.l(8L * p[i] + 1) - 1) / 2 == (Functions.SQRT.l(8L * p[i - 1] + 1) - 1) / 2) {
          return false;
        }
      }
      return true;
    });
  }
}
