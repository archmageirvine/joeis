package irvine.oeis.a135;

import irvine.oeis.gf.PowerOfTwoComposition;

/**
 * A135071 a(n) = [x^(2^n+n-2)] (x + x^2 + x^4 + x^8 + ... + x^(2^n))^n /(n*(n-1)/2) for n&gt;=2.
 * @author Gregory Morse
 */
public class A135071 extends PowerOfTwoComposition {

  /** Construct the sequence. */
  public A135071() {
    super(2, 2, true);
  }
}
