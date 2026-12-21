package irvine.oeis.a158;

import irvine.math.function.Functions;

/**
 * A158108 L.g.f.: exp(Sum_{n&gt;=1} a(n)*x^n/n) = 1 + x*exp(Sum_{n&gt;=1} sigma(n)*a(n)*x^n/n).
 * @author Gregory Morse
 */
public class A158108 extends A158258 {

  /** Construct the sequence. */
  public A158108() {
    super(n -> Functions.SIGMA1.z(n));
  }
}
