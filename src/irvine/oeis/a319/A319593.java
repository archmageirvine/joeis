package irvine.oeis.a319;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A319593 Decimal expansion of the probability that an integer triple is pairwise unitary coprime.
 * @author Gregory Morse
 */
public class A319593 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A319593() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 2, -1, 3, -2, 1, 2}, new int[] {1, 2, 2, 1}));
  }
}
