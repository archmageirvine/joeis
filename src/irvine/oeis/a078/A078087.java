package irvine.oeis.a078;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078087 Continued fraction expansion of Product_{p prime} (1 - 1/(p^2*(p+1))).
 * @author Gregory Morse
 */
public class A078087 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078087() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 0, -1}, new int[] {1, 1}));
  }
}
