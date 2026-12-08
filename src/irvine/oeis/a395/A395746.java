package irvine.oeis.a395;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.a265.A265388;

/**
 * A395746 Numbers m such that A265388(m) = A007947(m*(2*m-1)).
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A395746 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A395746() {
    super(1, 1, new A265388(), A395746::hasEveryPrime);
  }

  private static boolean hasEveryPrime(final int n, final Z g) {
    if (g.isZero()) {
      return false;
    }
    // The binomial gcd is squarefree and divides n*(2*n-1).
    // Strip every power of its primes without factoring the product.
    Z remaining = Z.valueOf(n).multiply(2L * n - 1);
    while (!remaining.isOne()) {
      final Z d = remaining.gcd(g);
      if (d.isOne()) {
        return false;
      }
      remaining = remaining.divide(d);
    }
    return true;
  }
}
