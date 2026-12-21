package irvine.oeis.a306;

import irvine.math.cr.RationalEulerProduct;
import irvine.oeis.cons.DecimalExpansionSequence;

/**
 * A306071 Decimal expansion of Sum_{n&gt;=1} (-1)^omega(n) phi(n)^2/n^4, where omega(n) is the number of distinct prime factors of n (A001221) and phi is Euler's totient function (A000010).
 * @author Gregory Morse
 */
public class A306071 extends DecimalExpansionSequence {

  /** Construct the sequence. */
  public A306071() {
    super(0, RationalEulerProduct.product(2, new int[] {1, 1, -1, 1}, new int[] {1, 1}));
  }
}
