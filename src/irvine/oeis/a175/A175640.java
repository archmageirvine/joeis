package irvine.oeis.a175;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A175640 Decimal expansion of Product_{p = prime} (1 +(3*p^2-1)/((p^2-1)*p*(p+1)) ).
 * @author Gregory Morse
 */
public class A175640 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A175640() {
    super(1, RationalEulerProduct.product(2, new int[] {1, 1, 2, -1, -1}, new int[] {1, 1, -1, -1}));
  }
}
