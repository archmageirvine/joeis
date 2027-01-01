package irvine.oeis.a358;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A358910 Number of integer partitions of n whose parts do not have weakly decreasing numbers of prime factors (A001222).
 * @author Gregory Morse
 */
public class A358910 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A358910() {
    super(0, false, p -> {
      for (int i = 1; i < p.length; ++i) {
        if (Functions.BIG_OMEGA.i(p[i - 1]) < Functions.BIG_OMEGA.i(p[i])) {
          return true;
        }
      }
      return false;
    });
  }
}
