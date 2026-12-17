package irvine.oeis.a262;

import irvine.oeis.gf.LogarithmicFactorialProduct;

/**
 * A262004 L.g.f.: log( Sum_{n&gt;=0} x^n/n! * Product_{k=1..n} (k^4 + 1) ).
 * @author Gregory Morse
 */
public class A262004 extends LogarithmicFactorialProduct {

  /** Construct the sequence. */
  public A262004() {
    super(4);
  }
}
