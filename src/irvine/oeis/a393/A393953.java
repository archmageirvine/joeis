package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393953 Decimal expansion of Product_{p prime} ((1 - 1/(p+1)^2) * (1 - 1/(p^2+1)^2)).
 * @author Gregory Morse
 */
public class A393953 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393953() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, 2, 4}, new int[] {1, 2, 3, 4, 3, 2, 1}));
  }
}
