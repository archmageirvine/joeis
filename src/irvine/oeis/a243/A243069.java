package irvine.oeis.a243;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a126.A126917;

/**
 * A243069 a(n) = smallest natural number that has not yet occurred among the first n terms of A126917.
 * @author Gregory Morse
 */
public class A243069 extends Sequence1 {

  private final A126917 mSeq = new A126917();
  private final Set<Z> mSeen = new HashSet<>();
  private Z mLeast = Z.ONE;

  @Override
  public Z next() {
    mSeen.add(mSeq.next());
    while (mSeen.remove(mLeast)) {
      mLeast = mLeast.add(1);
    }
    return mLeast;
  }
}
