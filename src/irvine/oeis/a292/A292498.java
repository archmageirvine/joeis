package irvine.oeis.a292;

import irvine.oeis.a258.A258936;

/**
 * A292498 G.f.: Sum_{n=-oo..+oo} Fibonacci(n+1) * x^n * (1-x^n)^n.
 * @author Gregory Morse
 */
public class A292498 extends A258936 {

  /** Construct the sequence. */
  public A292498() {
    super(true);
  }
}
