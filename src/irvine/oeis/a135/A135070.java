package irvine.oeis.a135;

import irvine.oeis.gf.PowerOfTwoComposition;

/**
 * A135070 a(n) = [x^(2^n+n-2)] (x + x^2 + x^4 + x^8 + ... + x^(2^n))^n for n&gt;=1.
 * @author Gregory Morse
 */
public class A135070 extends PowerOfTwoComposition {

  /** Construct the sequence. */
  public A135070() {
    super(1, 2, false);
  }
}
