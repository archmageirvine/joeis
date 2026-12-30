package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038020;

/**
 * A030254 Number of nonisomorphic groupoids with 1 idempotent and a nontrivial symmetry.
 * @author Gregory Morse
 */
public class A030254 extends Sequence1 {

  private final A038020 mTriangle = new A038020();
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 1);
  }
}
