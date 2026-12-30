package irvine.oeis.a376;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A376483 Perfect squares k for which sqrt(k) = (Sum of digits of k) - 2.
 * @author Gregory Morse
 */
public class A376483 extends Sequence1 {

  private int mN = 0;

  @Override
  public Z next() {
    // For d >= 3 digits, the root is at least 10^(d-1) > 18d.
    while (mN < 36) {
      final int square = ++mN * mN;
      if (Functions.DIGIT_SUM.i(square) == mN + 2) {
        return Z.valueOf(square);
      }
    }
    return null;
  }
}
