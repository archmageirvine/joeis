package irvine.oeis.a244;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A244149 a(n) = 2*(n*denominator(((n-1)*(n^2)+2^(n+1)-4)/(2*n))-n)/n+1.
 * @author Gregory Morse
 */
public class A244149 extends LambdaSequence {

  /** Construct the sequence. */
  public A244149() {
    super(1, n -> {
      final Z m = Z.valueOf(n);
      // n(n-1) is even, so the first part of the numerator
      // does not change the denominator after reduction.
      final Z r = Z.TWO.modPow(m, m).subtract(2);
      return m.divide(m.gcd(r)).multiply2().subtract(1);
    });
  }
}
