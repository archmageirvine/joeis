package irvine.oeis.a135;

import irvine.oeis.gf.PowerOfTwoComposition;

/**
 * A135068 a(n) = [x^(2^n+n-1)] (x + x^2 + x^4 + x^8 + ... + x^2^n)^n for n&gt;=1.
 * @author Gregory Morse
 */
public class A135068 extends PowerOfTwoComposition {

  /** Construct the sequence. */
  public A135068() {
    super(1, 1, false);
  }
}
