package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a038.A038020;

/**
 * A030249 Number of nonisomorphic idempotent groupoids with a nontrivial symmetry.
 * @author Gregory Morse
 */
public class A030249 extends Sequence0 {

  private final A038020 mTriangle = new A038020();
  private int mN = -1;

  @Override
  public Z next() {
    return mTriangle.get(++mN, mN);
  }
}
