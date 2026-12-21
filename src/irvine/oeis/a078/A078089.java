package irvine.oeis.a078;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078089 Continued fraction expansion of Product_{p prime &gt;= 3} (1 - 1/(p^2-p-1)).
 * @author Gregory Morse
 */
public class A078089 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078089() {
    super(0, RationalEulerProduct.product(3, new int[] {1, -1, -2}, new int[] {1, -1, -1}));
  }
}
