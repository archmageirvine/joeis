package irvine.oeis.a244;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A244159 Semigreedy Catalan Representation of nonnegative integers.
 * @author Gregory Morse
 */
public class A244159 extends Sequence0 {

  private Z mN = Z.NEG_ONE;
  private int mK;

  protected int[] nextDigits() {
    mN = mN.add(1);
    if (Functions.CATALAN.z(mK + 1).compareTo(mN) <= 0) {
      ++mK;
    }
    final int[] digits = new int[mK];
    Z r = mN;
    while (!r.isZero()) {
      for (int k = mK; k > 0; --k) {
        final Z c = Functions.CATALAN.z(k);
        if (c.compareTo(r) <= 0) {
          r = r.subtract(c);
          ++digits[mK - k];
        }
      }
    }
    return digits;
  }

  @Override
  public Z next() {
    final StringBuilder sb = new StringBuilder();
    for (final int d : nextDigits()) {
      sb.append(d);
    }
    return sb.length() == 0 ? Z.ZERO : new Z(sb.toString());
  }
}
