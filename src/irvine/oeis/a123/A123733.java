package irvine.oeis.a123;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A123733 Decimal expansion of Sum_{m&gt;=1} (-1)Sigma(m)/m^4.
 * @author Gregory Morse
 */
public class A123733 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A123733() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 0, 0, 0, -2, 0, 0, 2}, new int[] {1, 0, 0, -1, -1, 0, 0, 1}));
  }
}
