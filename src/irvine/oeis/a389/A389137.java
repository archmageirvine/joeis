package irvine.oeis.a389;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A389137 Decimal expansion of Product_{p prime} (1-3/p^3).
 * @author Gregory Morse
 */
public class A389137 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A389137() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, 0, -3}, new int[] {1}));
  }
}
