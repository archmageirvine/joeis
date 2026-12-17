package irvine.oeis.a262;

import irvine.oeis.transform.InvertTransform;

/**
 * A262001 G.f.: 1/(1 - x*F'(x)/F(x)) where F(x) = Sum_{n&gt;=0} x^n/n!*Product_{k=1..n} (k^2 + 1).
 * @author Gregory Morse
 */
public class A262001 extends InvertTransform {

  /** Construct the sequence. */
  public A262001() {
    super(0, new A262002());
  }
}
