package irvine.oeis.a271;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A271951 Decimal expansion of (1/2) Product_{p prime} 1+1/(p-1)^3, a constant related to I. M. Vinogradov's proof of the "ternary" Goldbach conjecture.
 * @author Gregory Morse
 */
public class A271951 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A271951() {
    super(1, RationalEulerProduct.product(2, new int[] {1, -3, 3}, new int[] {1, -3, 3, -1}).divide(2));
  }
}
