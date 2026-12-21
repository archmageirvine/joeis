package irvine.oeis.a078;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078082 Continued fraction expansion of Product_{p prime} (1 - 1/(p*(p+1))).
 * @author Gregory Morse
 */
public class A078082 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078082() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -1}, new int[] {1, 1}));
  }
}
