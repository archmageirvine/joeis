package irvine.oeis.a191;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A191622 Decimal expansion of the growth constant for the partial sums of maximal unitary squarefree divisors.
 * @author Gregory Morse
 */
public class A191622 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A191622() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -1, -1, 1}, new int[] {1, 1}));
  }
}
