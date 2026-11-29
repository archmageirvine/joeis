package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087585 a(1) = 12; a(n) = smallest multiple of a(n-1), not == 0 (mod 10) beginning with the digit reversal of a(n-1).
 * @author Sean A. Irvine
 */
public class A087585 extends Sequence1 {

  private Z mA = null;

  @Override
  public Z next() {
    if (mA == null) {
      mA = Z.valueOf(12);
      return mA;
    }
    final Z prefix = Functions.REVERSE.z(mA);
    final Z ten = Z.TEN;
    Z power = ten;
    Z rem = prefix.multiply(ten).mod(mA);
    while (true) {
      // Smallest nonnegative suffix giving divisibility by mA.
      Z suffix = mA.subtract(rem).mod(mA);
      // The resulting number must not end in zero.
      if (suffix.mod(ten).isZero()) {
        suffix = suffix.add(mA);
      }
      // Check that the suffix fits into exactly m digits.
      if (suffix.compareTo(power) < 0) {
        mA = prefix.multiply(power).add(suffix);
        return mA;
      }
      // Try the next suffix length.
      rem = rem.multiply(ten).mod(mA);
      power = power.multiply(ten);
    }
  }
}
