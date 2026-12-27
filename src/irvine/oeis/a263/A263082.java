package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.DivisorSubtractionLevels;
import irvine.oeis.Sequence0;

/**
 * A263082 a(n) = Max( A262503(k) : k=0,1,2,3,...,n ), where A262503(k) = largest x such that A155043(x) = k.
 * @author Gregory Morse
 */
public class A263082 extends Sequence0 {

  private final DivisorSubtractionLevels mTree = new DivisorSubtractionLevels();

  @Override
  public Z next() {
    mTree.nextLevel();
    return Z.valueOf(mTree.maximum());
  }
}
