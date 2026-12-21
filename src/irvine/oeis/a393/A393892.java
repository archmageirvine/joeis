package irvine.oeis.a393;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A393892 Decimal expansion of Product_{p prime} (1 - (p-1)/(p^6*(p+1))).
 * @author Gregory Morse
 */
public class A393892 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A393892() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, 0, 0, 0, 0, -1, 1}, new int[] {1, 1}));
  }
}
