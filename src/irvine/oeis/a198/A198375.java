package irvine.oeis.a198;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A198375 Smallest n-digit number whose product of digits is n or 0 if no number exists.
 * @author Gregory Morse
 */
public class A198375 extends LambdaSequence {

  /** Construct the sequence. */
  public A198375() {
    super(1, n -> {
      long k = n;
      Z res = Z.ZERO;
      Z place = Z.ONE;
      for (int d = 9; d >= 2; --d) {
        while (k % d == 0) {
          res = res.add(place.multiply(d));
          place = place.multiply(10);
          k /= d;
        }
      }
      return k > 1 ? Z.ZERO : Z.TEN.pow(n).subtract(place).divide(9).add(res);
    });
  }
}
