package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A381580 Numbers whose Chung-Graham representation (A381579) is palindromic.
 * @author Gregory Morse
 */
public class A381580 extends Sequence1 {

  private int mLength = 1;
  private Z mHalf = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final String half = mHalf.toString(3);
      if (2 * half.length() > mLength + 1) {
        ++mLength;
        mHalf = Z.THREE.pow((mLength - 1) / 2);
        continue;
      }
      mHalf = mHalf.add(1);
      Z sum = Z.ZERO;
      boolean two = false;
      for (int k = 0; k < mLength; ++k) {
        final int d = half.charAt(Math.min(k, mLength - 1 - k)) - '0';
        if (d == 2 && two) {
          sum = null;
          break;
        }
        if (d != 1) {
          two = d == 2;
        }
        sum = sum.add(Functions.FIBONACCI.z(2 * k + 2).multiply(d));
      }
      if (sum != null) {
        return sum;
      }
    }
  }
}
