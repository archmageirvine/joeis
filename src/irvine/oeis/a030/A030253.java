package irvine.oeis.a030;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;
import irvine.oeis.a038.A038018;

/**
 * A030253 Number of nonisomorphic groupoids with 1 idempotent.
 * @author Gregory Morse
 */
public class A030253 extends Sequence1 {

  private final A038018 mTriangle = new A038018();
  private int mN = 0;

  @Override
  public Z next() {
    return mTriangle.get(++mN, 1);
  }
}
