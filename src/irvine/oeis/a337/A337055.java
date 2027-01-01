package irvine.oeis.a337;

import java.util.HashSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A337055 Numbers that are k+A000010(k) for at least two different k.
 * @author Gregory Morse
 */
public class A337055 extends Sequence1 {

  private final HashSet<Z> mSeen = new HashSet<>();
  private final HashSet<Z> mRepeated = new HashSet<>();
  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      mN = mN.add(1);
      final Z value = mN.add(Functions.PHI.z(mN));
      if (!mSeen.add(value)) {
        mRepeated.add(value);
      }
      mSeen.remove(mN);
      if (mRepeated.remove(mN)) {
        return mN;
      }
    }
  }
}
