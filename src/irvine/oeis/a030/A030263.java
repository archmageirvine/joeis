package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038021;

/**
 * A030263 Number of nonisomorphic commutative groupoids with 1 idempotent.
 * @author Gregory Morse
 */
public class A030263 extends Sequence1 {

  private final A038021 mTriangle = new A038021();
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 1);
  }
}
