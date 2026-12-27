package irvine.oeis.a381;

import irvine.oeis.gf.BivariateBinomialProduct;

/**
 * A381011 a(n) = [(x*y)^n] Product_{k&gt;=1} (1 - x^k - y^k)^k.
 * @author Gregory Morse
 */
public class A381011 extends BivariateBinomialProduct {

  /** Construct the sequence. */
  public A381011() {
    super(-1, -1, 1, Power.FACTOR, Support.ALL, true);
  }
}
