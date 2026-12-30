package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a038.A038019;

/**
 * A030261 Number of nonisomorphic commutative groupoids with no idempotents and no symmetry.
 * @author Gregory Morse
 */
public class A030261 extends Sequence0 {

  private final A038019 mTriangle = new A038019(true, false);
  private int mN = -1;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 0);
  }
}
