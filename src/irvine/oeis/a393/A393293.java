package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393293 Decimal expansion of Product_{p prime} (1 - (p-1)^3/(p^3*(p^3-1))).
 * @author Gregory Morse
 */
public class A393293 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393293() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 1, -1, 2, -1}, new int[] {1, 1, 1}));
  }
}
