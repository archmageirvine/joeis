package irvine.oeis.a196;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a001.A001223;

/**
 * A196175 Positions of local minima in A001223.
 * @author Gregory Morse
 */
public class A196175 extends Sequence1 {

  private final A001223 mGaps = new A001223();
  private Z mLeft = mGaps.next();
  private Z mMiddle = mGaps.next();
  private long mN = 1;

  protected boolean accept(final Z left, final Z middle, final Z right) {
    return middle.compareTo(left) < 0 && middle.compareTo(right) < 0;
  }

  @Override
  public Z next() {
    while (true) {
      ++mN;
      final Z right = mGaps.next();
      final boolean keep = accept(mLeft, mMiddle, right);
      mLeft = mMiddle;
      mMiddle = right;
      if (keep) {
        return Z.valueOf(mN);
      }
    }
  }
}
