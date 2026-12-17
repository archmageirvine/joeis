package irvine.oeis.a262;

import irvine.oeis.gf.LogarithmicFactorialProduct;

/**
 * A262005 L.g.f.: log( Sum_{n&gt;=0} x^n/n! * Product_{k=1..n} (k^5 + 1) ).
 * @author Gregory Morse
 */
public class A262005 extends LogarithmicFactorialProduct {

  /** Construct the sequence. */
  public A262005() {
    super(5);
  }
}
