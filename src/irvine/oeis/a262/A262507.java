package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A262507 a(n) = number of times n occurs in A155043.
 * @author Gregory Morse
 */
public class A262507 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    mTree.nextLevel();
    return Z.valueOf(mTree.size());
  }
}
