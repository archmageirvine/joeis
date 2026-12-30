package irvine.oeis.a255;

import irvine.oeis.a248.A248876;

/**
 * A255839 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} [Sum_{k=0..3*n} binomial(3*n,k)^2 * x^k] / A(x)^n * x^n/n ).
 * @author Gregory Morse
 */
public class A255839 extends A248876 {

  /** Construct the sequence. */
  public A255839() {
    super(true);
  }
}
