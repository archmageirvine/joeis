package irvine.oeis.a176;

import irvine.oeis.a159.A159592;

/**
 * A176827 G.f.: Sum_{n&gt;=0} a(n)*x^n/3^(n(n-1)/2) = exp( Sum_{n&gt;=1} A(x/3^n)^n*x^n/n ).
 * @author Gregory Morse
 */
public class A176827 extends A159592 {

  /** Construct the sequence. */
  public A176827() {
    super(3, true);
  }
}
