package irvine.oeis.a348;

import irvine.math.z.Z;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A348552 Number of integer partitions of n with the same alternating product as alternating sum.
 * @author Gregory Morse
 */
public class A348552 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A348552() {
    super(0, false, p -> {
      Z num = Z.ONE;
      Z den = Z.ONE;
      for (int k = 0; k < p.length; ++k) {
        if ((k & 1) == 0) {
          num = num.multiply(p[k]);
        } else {
          den = den.multiply(p[k]);
        }
      }
      return num.equals(den.multiply(alternating(p)));
    });
  }
}
