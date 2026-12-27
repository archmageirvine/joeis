package irvine.oeis.a261;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A261089 a(n) = least k such that A155043(k) = n; positions of records in A155043.
 * @author Gregory Morse
 */
public class A261089 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    mTree.nextLevel();
    return Z.valueOf(mTree.first());
  }
}
