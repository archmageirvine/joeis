package irvine.oeis.a303;

import irvine.math.function.Functions;
import irvine.oeis.PartitionStatisticTriangle;

/**
 * A303138 Regular triangle where T(n,k) is the number of strict integer partitions of n with greatest common divisor k.
 * @author Gregory Morse
 */
public class A303138 extends PartitionStatisticTriangle {

  /** Construct the sequence. */
  public A303138() {
    super(1, true, (n, p) -> {
      int gcd = 0;
      for (final int v : p) {
        gcd = Functions.GCD.i(gcd, v);
      }
      return gcd;
    });
  }
}
