package irvine.oeis.a074;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A074893 Continued fraction for the Product_{p prime} (1 - 2/p^2) (A065474).
 * @author Gregory Morse
 */
public class A074893 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A074893() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -2}, new int[] {1}));
  }
}
