package irvine.oeis.a078;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A078080 Continued fraction for constant defined in A065493.
 * @author Gregory Morse
 */
public class A078080 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A078080() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, -2}, new int[] {1}).add(1).divide(2));
  }
}
