package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence1;

/**
 * A263081 a(n) = largest k for which A155043(k) &lt; A262508(n); a(n) = A262509(n) + A262909(n).
 * @author Gregory Morse
 */
public class A263081 extends Sequence1 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();
  private int mHigh;

  @Override
  public Z next() {
    while (true) {
      mTree.nextLevel();
      final int previous = mHigh;
      mHigh = mTree.maximum();
      if (mTree.level() > 0 && mTree.size() == 1) {
        return Z.valueOf(previous);
      }
    }
  }
}
