package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A262508 Numbers that occur only once in A155043; positions of zeros in A262505, ones in A262507.
 * @author Gregory Morse
 */
public class A262508 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    do {
      mTree.nextLevel();
    } while (mTree.size() != 1);
    return Z.valueOf(mTree.level());
  }
}
