package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A262509 Numbers n such that there is no other number k for which A155043(k) = A155043(n).
 * @author Gregory Morse
 */
public class A262509 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    do {
      mTree.nextLevel();
    } while (mTree.size() != 1);
    return Z.valueOf(mTree.first());
  }
}
