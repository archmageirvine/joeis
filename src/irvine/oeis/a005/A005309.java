package irvine.oeis.a005;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A005309 Fermionic string states.
 * @author Sean A. Irvine
 */
public class A005309 extends EulerTransform {

  /** Construct the sequence. */
  public A005309() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    // Replace 1+x^k by (1-x^(2k))/(1-x^k).
    return Z.valueOf(2L * (mN - 1) - ((mN & 1) == 0 ? mN / 2 - 1 : 0));
  }
}
