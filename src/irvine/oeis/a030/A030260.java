package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a038.A038021;

/**
 * A030260 Number of nonisomorphic commutative groupoids with no idempotents.
 * @author Gregory Morse
 */
public class A030260 extends Sequence0 {

  private final A038021 mTriangle = new A038021();
  private int mN = -1;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 0);
  }
}
