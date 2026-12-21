package irvine.oeis.a072;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A072101 Continued fraction expansion of Product_{p prime} (1 - 1/(p^2-1)).
 * @author Gregory Morse
 */
public class A072101 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A072101() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -2}, new int[] {1, 0, -1}));
  }
}
