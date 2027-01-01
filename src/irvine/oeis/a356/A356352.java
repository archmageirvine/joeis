package irvine.oeis.a356;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A356352 a(n) = GCD of run lengths in binary expansion of n.
 * @author Gregory Morse
 */
public class A356352 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A356352() {
    super(0, Z.ZERO, runs -> {
      long gcd = 0;
      for (final int r : runs) {
        gcd = Functions.GCD.l(gcd, r);
      }
      return Z.valueOf(gcd);
    });
  }
}
