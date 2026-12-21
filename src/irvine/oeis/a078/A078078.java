package irvine.oeis.a078;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078078 Continued fraction for constant defined in A065464.
 * @author Gregory Morse
 */
public class A078078 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078078() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -2, 1}, new int[] {1}));
  }
}
