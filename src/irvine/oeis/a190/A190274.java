package irvine.oeis.a190;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a000.A000040;

/**
 * A190274 Numbers n such that n' = p^2-1, with n = semiprime = p*q, n' is the arithmetic derivative of n. Also: semiprimes of the form p*(p^2-p-1).
 * @author Gregory Morse
 */
public class A190274 extends Sequence1 {

  private final A000040 mPrimes = new A000040();

  @Override
  public Z next() {
    while (true) {
      final Z p = mPrimes.next();
      final Z q = p.square().subtract(p).subtract(1);
      if (q.isProbablePrime()) {
        return p.multiply(q);
      }
    }
  }
}
