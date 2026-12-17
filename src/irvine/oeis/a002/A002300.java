package irvine.oeis.a002;

import irvine.math.z.Z;
import irvine.oeis.transform.EulerTransform;

/**
 * A002300 Coefficients in the expansion of B^2*C^3 in Watson's notation of page 118.
 * @author Sean A. Irvine
 */
public class A002300 extends EulerTransform {

  /** Construct the sequence. */
  public A002300() {
    super(0, 1);
  }

  @Override
  protected Z advance() {
    return Z.valueOf(mN % 7 == 0 ? -5 : -2);
  }
}
