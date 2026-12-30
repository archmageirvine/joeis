package irvine.oeis.a253;

import irvine.math.z.Z;
import irvine.oeis.a095.A095258;

/**
 * A253415 Smallest missing number within the first n terms in A095258.
 * @author Gregory Morse
 */
public class A253415 extends A095258 {

  private Z mLeast = Z.ONE;

  /** Construct the sequence. */
  public A253415() {
    setOffset(2);
  }

  @Override
  public Z next() {
    if (mSeen.isEmpty()) {
      super.next();
    }
    super.next();
    while (mSeen.contains(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return mLeast;
  }
}
