package irvine.oeis.a238;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A238871 Number of weakly unimodal compositions of n with absolute difference of successive parts &lt;= 1.
 * @author Gregory Morse
 */
public class A238871 extends Sequence0 {

  private Z[] mTerms = {Z.ONE};
  private int mN = -1;

  private static void extend(final Z[] coefficients, final int h) {
    System.arraycopy(coefficients, 0, coefficients, h, coefficients.length - h);
    Arrays.fill(coefficients, 0, h, Z.ZERO);
    for (int i = h; i < coefficients.length; ++i) {
      coefficients[i] = coefficients[i].add(coefficients[i - h]);
    }
  }

  @Override
  public Z next() {
    if (++mN >= mTerms.length) {
      final int size = 2 * mTerms.length;
      final Z[] side = new Z[size];
      final Z[] square = new Z[size];
      final Z[] result = new Z[size];
      Arrays.fill(side, Z.ZERO);
      Arrays.fill(square, Z.ZERO);
      Arrays.fill(result, Z.ZERO);
      side[0] = Z.ONE;
      square[0] = Z.ONE;
      result[0] = Z.ONE;
      for (int h = 1; h < size; ++h) {
        // A nonempty run of peak parts joins the two independent arms.
        extend(square, h);
        for (int n = h; n < size; ++n) {
          result[n] = result[n].add(square[n]);
        }
        // If A = x^h/(1-x^h), the new arm is 1 + A*side.
        extend(square, h);
        extend(side, h);
        for (int n = h; n < size; ++n) {
          square[n] = square[n].add(side[n].shiftLeft(1));
        }
        square[0] = Z.ONE;
        side[0] = Z.ONE;
      }
      mTerms = result;
    }
    return mTerms[mN];
  }
}
