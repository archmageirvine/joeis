package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A001938 Expansion of k/(4*q^(1/2)) in powers of q, where k defined by sqrt(k) = theta_2(0, q)/theta_3(0, q).
 * @author Sean A. Irvine
 */
public class A001938 extends Sequence0 {

  private EtaProductSequence mEta;

  /**
   * Return the exponent of the product.
   * @return exponent
   */
  protected int power() {
    return 4;
  }

  @Override
  public Z next() {
    if (mEta == null) {
      final int p = power();
      mEta = new EtaProductSequence(0, "[1," + p + ";2," + (-3 * p) + ";4," + (2 * p) + "]");
    }
    return mEta.next();
  }
}
