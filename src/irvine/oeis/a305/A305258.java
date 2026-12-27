package irvine.oeis.a305;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A305258 List of y-coordinates of a point moving in a smooth counterclockwise spiral rotated by Pi/4.
 * @author Gregory Morse
 */
public class A305258 extends Sequence0 {

  private long mLength = 1;
  private long mK = 0;

  @Override
  public Z next() {
    final long y = Math.min(mK, mLength - mK);
    final Z res = Z.valueOf((mLength & 1) == 0 ? y : -y);
    if (++mK == mLength) {
      ++mLength;
      mK = 0;
    }
    return res;
  }
}
