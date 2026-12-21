package irvine.oeis.a367;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A367822 Decimal expansion of the asymptotic mean of psi(k)/phi(k), where psi(k) is the Dedekind psi function (A001615) and phi(k) is the Euler totient function (A000010).
 * @author Gregory Morse
 */
public class A367822 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A367822() {
    super(1, RationalEulerProduct.product(2, new int[] {1, -1, 2}, new int[] {1, -1}));
  }
}
