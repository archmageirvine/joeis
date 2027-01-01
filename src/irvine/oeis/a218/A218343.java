package irvine.oeis.a218;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A218343 a(n) is the largest n-digit palindromic integer surrounded by twin primes, if one exists, or 0 otherwise.
 * @author Gregory Morse
 */
public class A218343 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    if (++mN == 1) {
      return Z.SIX;
    }
    final Z low = Z.TEN.pow((mN - 1) / 2);
    for (Z k = low.multiply(9).subtract(1); k.compareTo(low) >= 0; k = k.subtract(1)) {
      final String s = k.toString();
      if ((s.charAt(0) & 1) == 0) {
        final Z v = new Z(s + new StringBuilder(s.substring(0, mN / 2)).reverse());
        if (v.subtract(1).isProbablePrime() && v.add(1).isProbablePrime()) {
          return v;
        }
      }
    }
    return Z.ZERO;
  }
}
