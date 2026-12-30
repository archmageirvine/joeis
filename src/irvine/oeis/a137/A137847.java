package irvine.oeis.a137;

import irvine.math.z.Z;
import irvine.oeis.a064.A064413;

/**
 * A137847 Smallest number missing in the EKG sequence (A064413) after n terms.
 * @author Gregory Morse
 */
public class A137847 extends A064413 {

  private Z mLeast = Z.TWO;

  @Override
  public Z next() {
    super.next();
    while (mSeen.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return mLeast;
  }
}
