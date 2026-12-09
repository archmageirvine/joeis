package irvine.oeis.a147;

import irvine.math.lattice.FccOrbitGrowth;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A147552 Consider the cellular automaton based on the f.c.c. lattice described in A151776; sequence gives number of ON cells in generation n that lie in the (x,y) plane.
 * ON cells in generation n that lie in the (x,y) plane.
 * @author Gregory Morse
 */
public class A147552 extends Sequence0 {

  private final FccOrbitGrowth mGrowth = new FccOrbitGrowth();
  private Z mTotal = Z.ZERO;
  private long mN = -1;

  @Override
  public Z next() {
    if (++mN == 0) {
      return Z.ZERO;
    }
    if (mN > 1) {
      mGrowth.advance();
    }
    mTotal = mTotal.add(mGrowth.planeBirths());
    return mTotal;
  }
}
