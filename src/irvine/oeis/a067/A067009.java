package irvine.oeis.a067;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A067009 Continued fraction expansion of Product_{p prime} (1 + 1/(p+1)^2).
 * @author Gregory Morse
 */
public class A067009 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A067009() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, 2}, new int[] {1, 2, 1}));
  }
}
