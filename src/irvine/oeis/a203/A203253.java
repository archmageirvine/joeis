package irvine.oeis.a203;

import irvine.oeis.gf.ExponentialSections;

/**
 * A203253 L.g.f.: Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} x^n/n * exp( Sum_{k&gt;=1} a(n*k)*x^(n*k)/k ).
 * @author Gregory Morse
 */
public class A203253 extends ExponentialSections {

  /** Construct the sequence. */
  public A203253() {
    super(1);
  }
}
