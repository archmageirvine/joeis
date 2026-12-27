package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A262503 a(n) = largest k such that A155043(k) = n.
 * @author Gregory Morse
 */
public class A262503 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    mTree.nextLevel();
    return Z.valueOf(mTree.last());
  }
}
