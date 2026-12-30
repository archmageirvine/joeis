package irvine.oeis.a035;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A035027 Greatest integer that is &lt;= the sum of the n-th powers of its digits.
 * @author Gregory Morse
 */
public class A035027 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    final Z[] powers = new Z[10];
    ++mN;
    for (int d = 0; d < powers.length; ++d) {
      powers[d] = Z.valueOf(d).pow(mN);
    }
    // The surplus d^n - d*place is convex in d, so a free digit
    // contributes at most the better of the two endpoints 0 and 9.
    Z surplus = Z.ZERO;
    Z place = Z.ONE;
    while (place.compareTo(surplus.add(powers[9])) <= 0) {
      surplus = surplus.add(powers[9].subtract(place.multiply(9)).max(Z.ZERO));
      place = place.multiply(10);
    }
    // Choose the largest digit still allowing a nonnegative final surplus.
    Z res = Z.ZERO;
    while (!Z.ONE.equals(place)) {
      place = place.divide(10);
      surplus = surplus.subtract(powers[9].subtract(place.multiply(9)).max(Z.ZERO));
      for (int d = 9; d >= 0; --d) {
        final Z next = surplus.add(powers[d]).subtract(place.multiply(d));
        if (next.signum() >= 0) {
          surplus = next;
          res = res.multiply(10).add(d);
          break;
        }
      }
    }
    return res;
  }
}
