package irvine.oeis.a262;

import irvine.oeis.gf.LogarithmicFactorialProduct;

/**
 * A262002 L.g.f.: log( Sum_{n&gt;=0} x^n/n! * Product_{k=1..n} (k^2 + 1) ).
 * @author Gregory Morse
 */
public class A262002 extends LogarithmicFactorialProduct {

  /** Construct the sequence. */
  public A262002() {
    super(2);
  }
}
