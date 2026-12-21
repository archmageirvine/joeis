package irvine.oeis.a109;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A109695 Decimal expansion of Sum_{n&gt;=1} 1/phi(n)^2.
 * @author Gregory Morse
 */
public class A109695 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A109695() {
    super(1, RationalEulerProduct.product(2, new int[] {1, -2, 1, 2, -1}, new int[] {1, -2, 0, 2, -1}));
  }
}
