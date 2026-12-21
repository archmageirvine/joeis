package irvine.oeis.a123;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A123732 Decimal expansion of Sum_{m&gt;=1} (-1)Sigma(m)/m^3.
 * @author Gregory Morse
 */
public class A123732 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A123732() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 0, 0, -2, 0, 2}, new int[] {1, 0, -1, -1, 0, 1}));
  }
}
