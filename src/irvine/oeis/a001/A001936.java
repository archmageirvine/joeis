package irvine.oeis.a001;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.transform.EtaProductSequence;

/**
 * A001936 Expansion of q^(-1/4) * (eta(q^4) / eta(q))^2 in powers of q.
 * @author Sean A. Irvine
 */
public class A001936 extends Sequence0 {

  private EtaProductSequence mEta;

  /**
   * Return the exponent of the product.
   * @return exponent
   */
  protected int power() {
    return 2;
  }

  @Override
  public Z next() {
    if (mEta == null) {
      final int p = power();
      mEta = new EtaProductSequence(0, "[1," + -p + ";4," + p + "]");
    }
    return mEta.next();
  }
}
