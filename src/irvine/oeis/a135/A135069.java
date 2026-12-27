package irvine.oeis.a135;

import irvine.oeis.gf.PowerOfTwoComposition;

/**
 * A135069 a(n) = [x^(2^n+n-1)] (x + x^2 + x^4 + x^8 + ... + x^(2^n))^n / n for n&gt;=1.
 * @author Gregory Morse
 */
public class A135069 extends PowerOfTwoComposition {

  /** Construct the sequence. */
  public A135069() {
    super(1, 1, true);
  }
}
