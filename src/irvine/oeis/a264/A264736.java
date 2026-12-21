package irvine.oeis.a264;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A264736 Decimal expansion of Product_{p prime &gt; 2} 1-1/(p^2-3p+3), a constant related to I. M. Vinogradov's proof of the "ternary" Goldbach conjecture.
 * @author Gregory Morse
 */
public class A264736 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A264736() {
    super(0, RationalEulerProduct.product(3, new int[] {1, -3, 2}, new int[] {1, -3, 3}));
  }
}
