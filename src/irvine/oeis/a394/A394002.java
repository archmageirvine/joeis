package irvine.oeis.a394;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A394002 Decimal expansion of Product_{p prime} (1 - (3*p-1)/(p^2*(p+1))).
 * @author Gregory Morse
 */
public class A394002 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A394002() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -3, 1}, new int[] {1, 1}));
  }
}
