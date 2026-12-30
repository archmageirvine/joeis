package irvine.oeis.a372;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A372322 a(n) = A010846(A372111(n)).
 * @author Gregory Morse
 */
public class A372322 extends SimpleTransformSequence {

  // Count products of powers of the allowed primes up to the partial sum.
  private static Z count(final Z[] primes, final int k, final Z limit) {
    if (k == 0) {
      return Z.ONE;
    }
    Z sum = Z.ZERO;
    for (Z m = limit; !m.isZero(); m = m.divide(primes[k - 1])) {
      sum = sum.add(count(primes, k - 1, m));
    }
    return sum;
  }

  /** Construct the sequence. */
  public A372322() {
    super(1, new A372111(), n -> {
      final Z[] primes = Jaguar.factor(n).toZArray();
      return count(primes, primes.length, n);
    });
  }
}
