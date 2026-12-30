package irvine.oeis.a230;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A230742 Successive quadruplets 30*q, 30*q-5, 30*q+5, 30*q+10 in A064413(n).
 * @author Gregory Morse
 */
public class A230742 extends A064413 {

  private final Z[] mWindow = new Z[4];
  private int mIndex = 4;

  /** Construct the sequence. */
  public A230742() {
    super(0, 2);
  }

  @Override
  public Z next() {
    while (mIndex == 4) {
      System.arraycopy(mWindow, 1, mWindow, 0, 3);
      mWindow[3] = super.next();
      final Z t = mWindow[0];
      if (t != null && t.mod(30) == 0 && t.subtract(5).equals(mWindow[1]) && t.add(5).equals(mWindow[2]) && t.add(10).equals(mWindow[3])) {
        mIndex = 0;
      }
    }
    return mWindow[mIndex++];
  }
}
