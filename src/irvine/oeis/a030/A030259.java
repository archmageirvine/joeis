package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a038.A038023;

/**
 * A030259 Number of nonisomorphic commutative idempotent groupoids with a nontrivial symmetry.
 * @author Gregory Morse
 */
public class A030259 extends Sequence0 {

  private final A038023 mTriangle = new A038023();
  private int mN = -1;

  @Override
  public Z next() {
    return mTriangle.get(++mN, mN);
  }
}
