package irvine.oeis.a333;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A333236 Largest digit in the decimal expansion of 1/n.
 * @author Gregory Morse
 */
public class A333236 extends LambdaSequence {

  /** Construct the sequence. */
  public A333236() {
    super(1, n -> {
      Z best = Z.ZERO;
      Z r = Z.ONE;
      for (long k = 0; k <= n && !r.isZero() && best.longValue() < 9; ++k) {
        final Z[] qr = r.divideAndRemainder(Z.valueOf(n));
        best = best.max(qr[0]);
        r = qr[1].multiply(10);
      }
      return best;
    });
  }
}
