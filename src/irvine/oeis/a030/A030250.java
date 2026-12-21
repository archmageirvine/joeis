package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.a038.A038018;

/**
 * A030250 Number of nonisomorphic groupoids with no idempotents.
 * @author Gregory Morse
 */
public class A030250 extends Sequence0 {

  private final A038018 mTriangle = new A038018();
  private int mN = -1;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 0);
  }
}
