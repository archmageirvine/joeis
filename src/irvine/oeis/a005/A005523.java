package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.a246.A246655;

/**
 * A005523 a(n) = maximum number of rational points on an elliptic curve over GF(q), where q = A246655(n) is the n-th prime power &gt; 1.
 * @author Gregory Morse
 */
public class A005523 extends A246655 {

  @Override
  public Z a(final Z n) {
    return a(n.longValueExact());
  }

  @Override
  public Z a(final long n) {
    return new A005523().skip(n - 1).next();
  }

  @Override
  public Z next() {
    final Z q = super.next();
    final Z t = q.multiply(4).sqrt();
    // Waterhouse: for a nonsquare proper prime power, lower the
    // Hasse bound by one when the characteristic divides t.
    return q.add(t).add(t.gcd(q).isOne() || q.isSquare() || t.equals(q) ? 1 : 0);
  }
}
