package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence1;

/**
 * A262909 a(n) = greatest k such that A155043(k+A262509(n)) &lt; A155043(A262509(n)).
 * @author Gregory Morse
 */
public class A262909 extends Sequence1 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    while (true) {
      final int previous = mTree.maximum();
      mTree.nextLevel();
      if (mTree.level() > 0 && mTree.size() == 1) {
        return Z.valueOf(previous - mTree.first());
      }
    }
  }
}
