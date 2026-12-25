package irvine.oeis.a377;

import irvine.oeis.base.ZeckendorfQuotient;

/**
 * A377209 Zeckendorf-Niven numbers (A328208) k such that k/z(k) is also a Zeckendorf-Niven number, where z(k) = A007895(k) is the number of terms in the Zeckendorf representation of k.
 * @author Gregory Morse
 */
public class A377209 extends ZeckendorfQuotient {

  /** Construct the sequence. */
  public A377209() {
    super(2);
  }
}
