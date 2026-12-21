package irvine.oeis.a078;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078085 Continued fraction expansion of Product_{p prime} (1 - 1/(p^3*(p+1))).
 * @author Gregory Morse
 */
public class A078085 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078085() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 0, 0, -1}, new int[] {1, 1}));
  }
}
