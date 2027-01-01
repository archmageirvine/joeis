package irvine.oeis.a247;

import irvine.oeis.a212.A212370;

/**
 * A247030 G.f.: 1 = Sum_{n&gt;=0} a(n)*x^n * [ Sum_{k=0..n+1} binomial(n+1, k)^2*(-x)^k ]^3.
 * @author Gregory Morse
 */
public class A247030 extends A212370 {

  /** Construct the sequence. */
  public A247030() {
    super(3);
  }
}
