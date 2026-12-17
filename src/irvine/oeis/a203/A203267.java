package irvine.oeis.a203;

import irvine.oeis.gf.ExponentialSections;

/**
 * A203267 L.g.f.: Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} x^n/n * exp( Sum_{k&gt;=1} 3*a(n*k)*x^(n*k)/k ).
 * @author Gregory Morse
 */
public class A203267 extends ExponentialSections {

  /** Construct the sequence. */
  public A203267() {
    super(3);
  }
}
