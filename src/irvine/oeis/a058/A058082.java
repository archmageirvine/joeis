package irvine.oeis.a058;

import java.math.BigInteger;

import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A058082 a(1) = 1; a(n+1) = sum of terms in continued fraction for the sum of the continued fractions, [a(1); a(2), a(3), ..., a(n)] and [0; a(1), a(2), a(3), ..., a(n)].
 * @author Sean A. Irvine
 */
public class A058082 extends CachedSequence {

  /** Construct the sequence. */
  public A058082() {
    super(1);
  }

  @Override
  protected Z compute(final Z index) {
    final int n = index.intValueExact();
    if (n == 1) {
      return Z.ONE;
    }
    // Compute the convergent p/q from the last partial quotient back to the first.
    BigInteger p = BigInteger.ONE;
    BigInteger q = BigInteger.ZERO;
    for (int k = n - 1; k > 0; --k) {
      final BigInteger t = a(k).bigIntegerValue().multiply(p).add(q);
      q = p;
      p = t;
    }
    // Sum the Euclidean quotients of (p^2 + q^2)/(p*q).
    BigInteger num = p.multiply(p).add(q.multiply(q));
    BigInteger den = p.multiply(q);
    BigInteger sum = BigInteger.ZERO;
    while (den.signum() != 0) {
      final BigInteger[] qr = num.divideAndRemainder(den);
      sum = sum.add(qr[0]);
      num = den;
      den = qr[1];
    }
    return Z.valueOf(sum);
  }
}
