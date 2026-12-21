package irvine.oeis.a369;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A369095 Decimal expansion of the asymptotic probability that 3 random integer 3 X 3 matrices generate the ring M_3(Z).
 * @author Gregory Morse
 */
public class A369095 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A369095() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 0, 0, 0, -2, -2, -1, 2, 3, 2, 0, -2, -2, 0, 1}, new int[] {1}));
  }
}
