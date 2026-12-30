package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038023;

/**
 * A030265 Number of nonisomorphic commutative groupoids with 1 idempotent and a nontrivial symmetry.
 * @author Gregory Morse
 */
public class A030265 extends Sequence1 {

  private final A038023 mTriangle = new A038023();
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 1);
  }
}
