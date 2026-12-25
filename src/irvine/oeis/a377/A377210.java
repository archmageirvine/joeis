package irvine.oeis.a377;

import irvine.oeis.base.ZeckendorfQuotient;

/**
 * A377210 Zeckendorf-Niven numbers (A328208) k such that m = k/z(k) and m/z(m) are also Zeckendorf-Niven numbers, where z(k) = A007895(k) is the number of terms in the Zeckendorf representation of k.
 * @author Gregory Morse
 */
public class A377210 extends ZeckendorfQuotient {

  /** Construct the sequence. */
  public A377210() {
    super(3);
  }
}
