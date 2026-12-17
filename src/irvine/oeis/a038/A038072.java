package irvine.oeis.a038;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A038072 Shifts left under Euler transform.
 * @author Sean A. Irvine
 */
public class A038072 extends EulerTransform {

  /** Construct the sequence. */
  public A038072() {
    super(1, -1);
  }

  @Override
  protected Z advance() {
    return mN == 1 ? Z.NEG_ONE : mBs.get(mN - 1);
  }
}
