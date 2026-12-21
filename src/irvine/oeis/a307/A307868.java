package irvine.oeis.a307;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A307868 Decimal expansion of the asymptotic mean of phi(k)/psi(k), where phi(k) is Euler totient function (A000010) and psi(k) is Dedekind psi function (A001615).
 * @author Gregory Morse
 */
public class A307868 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A307868() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -2}, new int[] {1, 1}));
  }
}
