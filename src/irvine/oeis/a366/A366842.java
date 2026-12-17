package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A366842 Number of integer partitions of n whose odd parts have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A366842 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A366842() {
    super(0, false, p -> {
      long gcd = 0;
      for (final int v : p) {
        if ((v & 1) == 1) {
          gcd = Functions.GCD.l(gcd, v);
        }
      }
      return gcd > 1;
    });
  }
}
