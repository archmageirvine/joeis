package irvine.oeis.a316;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticsSequence;

/**
 * A316432 Number of integer partitions of n whose length is equal to the GCD of all parts.
 * @author Gregory Morse
 */
public class A316432 extends PartitionStatisticsSequence {

  /** Construct the sequence. */
  public A316432() {
    super(1, false, p -> {
      if (p[p.length - 1] < p.length) {
        return false;
      }
      long gcd = 0;
      for (final int v : p) {
        if (v % p.length != 0) {
          return false;
        }
        gcd = Functions.GCD.l(gcd, v);
      }
      return gcd == p.length;
    });
  }
}
