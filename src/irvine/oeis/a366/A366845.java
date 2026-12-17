package irvine.oeis.a366;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A366845 Number of integer partitions of n that contain at least one even part and whose halved even parts are relatively prime.
 * @author Gregory Morse
 */
public class A366845 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A366845() {
    super(0, false, p -> {
      long gcd = 0;
      for (final int v : p) {
        if ((v & 1) == 0) {
          gcd = Functions.GCD.l(gcd, v);
        }
      }
      return gcd == 2;
    });
  }
}
