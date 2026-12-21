package irvine.oeis.a335;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A335818 Decimal expansion of Sum_{k&gt;=1} 1/phi(k)^3, where phi is the Euler totient function.
 * @author Gregory Morse
 */
public class A335818 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A335818() {
    super(1, RationalEulerProduct.product(2, new int[] {1, -3, 3, -1, 3, -3, 1}, new int[] {1, -3, 3, -2, 3, -3, 1}));
  }
}
