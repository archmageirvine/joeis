package irvine.oeis.a340;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A340153 Decimal expansion of Product_{p prime} (1 - 2/p^3).
 * @author Gregory Morse
 */
public class A340153 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A340153() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, 0, -2}, new int[] {1}));
  }
}
