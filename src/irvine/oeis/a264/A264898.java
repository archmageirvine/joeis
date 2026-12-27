package irvine.oeis.a264;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence1;

/**
 * A264898 Numbers m such that A155043(n+1) = A155043(n).
 * @author Gregory Morse
 */
public class A264898 extends Sequence1 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private int mN;
  private int mLast;

  @Override
  public Z next() {
    while (true) {
      final int previous = mLast;
      mLast = mTree.depth(++mN);
      if (mLast == previous) {
        return Z.valueOf(mN - 1);
      }
    }
  }
}
