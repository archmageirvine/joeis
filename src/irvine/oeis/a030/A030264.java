package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038019;

/**
 * A030264 Number of nonisomorphic commutative groupoids with 1 idempotent and no symmetry.
 * @author Gregory Morse
 */
public class A030264 extends Sequence1 {

  private final A038019 mTriangle = new A038019(true, false);
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 1);
  }
}
