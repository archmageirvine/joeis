package irvine.oeis.a100;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A100769 Beginning with 1, least positive integer not occurring earlier such that the n-th partial concatenation is a multiple of n.
 * @author Gregory Morse
 */
public class A100769 extends Sequence1 {

  private final BitSet mUsed = new BitSet();
  private int mN = 0;
  private Z mPrefix = Z.ZERO;

  @Override
  public Z next() {
    final long r = mPrefix.mod(++mN);
    for (long place = 10; ; place *= 10) {
      final long lo = place / 10;
      final long residue = -r * (place % mN);
      long k = lo + Math.floorMod(residue - lo, mN);
      while (k < place && mUsed.get(Math.toIntExact(k))) {
        k += mN;
      }
      if (k < place) {
        mPrefix = mPrefix.multiply(place).add(k);
        mUsed.set(Math.toIntExact(k));
        return Z.valueOf(k);
      }
    }
  }
}
