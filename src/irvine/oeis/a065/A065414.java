package irvine.oeis.a065;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A065414 Decimal expansion of rank 2 Artin constant Product_{p prime} (1-1/(p^3-p^2)).
 * @author Gregory Morse
 */
public class A065414 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A065414() {
    super(0, RationalEulerProduct.product(2, new int[] {1, -1, 0, -1}, new int[] {1, -1}));
  }
}
