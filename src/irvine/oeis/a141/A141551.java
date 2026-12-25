package irvine.oeis.a141;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A141551 Numbers k with property that if d divides k, then tau(tau(d)) also divides k.
 * @author Gregory Morse
 */
public class A141551 extends FilterSequence {

  /** Construct the sequence. */
  public A141551() {
    super(1, new A000027(), A141551::is);
  }

  private static boolean is(final Z n) {
    for (final Z d : Jaguar.factor(n).divisors()) {
      if (!n.mod(Functions.SIGMA0.z(Functions.SIGMA0.z(d))).isZero()) {
        return false;
      }
    }
    return true;
  }
}
