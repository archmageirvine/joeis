package irvine.oeis.a370;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A370746 Decimal expansion of Sum_{k&gt;=1} 1/(k*phi(2*k)), where phi is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A370746 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A370746() {
    super(1, RationalEulerProduct.product(2, new int[] {1, -1, 0, 1}, new int[] {1, -1, -1, 1}).multiply(4).divide(5));
  }
}
