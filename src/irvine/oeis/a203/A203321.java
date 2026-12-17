package irvine.oeis.a203;

import irvine.math.function.Functions;
import irvine.oeis.gf.ExponentialSections;

/**
 * A203321 L.g.f.: Sum_{n&gt;=1} a(n)*x^n/n = Sum_{n&gt;=1} x^n/n * exp( Sum_{k&gt;=1} sigma(n*k)*x^(n*k)/k ).
 * @author Gregory Morse
 */
public class A203321 extends ExponentialSections {

  /** Construct the sequence. */
  public A203321() {
    super(Functions.SIGMA1::z);
  }
}
