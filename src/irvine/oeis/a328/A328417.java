package irvine.oeis.a328;

import irvine.math.group.TwoFactorUnitGroups;
import irvine.math.z.Z;
import irvine.oeis.RecordPositionSequence;
import irvine.oeis.Sequence1;

/**
 * A328417 Numbers k such that A328412(k) sets a new record; numbers k such that (Z/mZ)* = C_2 X C_(2k) has more solutions for m than all k' &lt; k, where (Z/mZ)* is the multiplicative group of integers modulo m.
 * @author Gregory Morse
 */
public class A328417 extends RecordPositionSequence {

  private static class Counts extends Sequence1 {
    private int[] mCounts = {0};
    private int mN = 0;

    @Override
    public Z next() {
      if (++mN == mCounts.length) {
        mCounts = TwoFactorUnitGroups.counts(Math.max(32, Math.multiplyExact(2, mCounts.length - 1)));
      }
      return Z.valueOf(mCounts[mN]);
    }
  }

  /** Construct the sequence. */
  public A328417() {
    super(new Counts(), 1);
  }
}
