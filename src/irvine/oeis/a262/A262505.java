package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A262505 Distance between the positions of the first and the last occurrence of n in A155043: a(n) = A262503(n) - A261089(n).
 * @author Gregory Morse
 */
public class A262505 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    mTree.nextLevel();
    return Z.valueOf(mTree.last() - mTree.first());
  }
}
