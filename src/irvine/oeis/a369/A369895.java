package irvine.oeis.a369;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.base.UnitaryDivisorOrbit;

/**
 * A369895 Irregular triangle of iteration steps of A063919 until the end of the terminal cycle is reached, read by rows.
 * @author Gregory Morse
 */
public class A369895 extends Sequence1 {

  private final Set<Z> mSeen = new HashSet<>();
  private Z mStart = Z.ZERO;
  private Z mCurrent = null;

  @Override
  public Z next() {
    if (mCurrent == null || mSeen.contains(mCurrent)) {
      mCurrent = mStart = mStart.add(1);
      mSeen.clear();
    }
    final Z result = mCurrent;
    mSeen.add(result);
    mCurrent = result.isOne() ? result : UnitaryDivisorOrbit.step(result);
    return result;
  }
}
