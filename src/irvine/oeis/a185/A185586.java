package irvine.oeis.a185;

import java.util.ArrayDeque;
import java.util.Deque;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A185586 EKG sequence (A064413) written clockwise as a square spiral and read counterclockwise.
 * @author Gregory Morse
 */
public class A185586 extends A064413 {

  private final Deque<Z> mBlock = new ArrayDeque<>();
  private int mSide = 0;
  private boolean mShort = false;

  @Override
  public Z next() {
    if (mBlock.isEmpty()) {
      // The spiral of even side s ends with two reversed runs of lengths 3s-4 and s.
      if (!mShort) {
        mSide += 2;
      }
      final int len = mShort ? mSide : 3 * mSide - 4;
      for (int k = 0; k < len; ++k) {
        mBlock.push(super.next());
      }
      mShort = !mShort;
    }
    return mBlock.pop();
  }
}
