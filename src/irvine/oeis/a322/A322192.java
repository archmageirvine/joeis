package irvine.oeis.a322;

import irvine.oeis.transform.FromLogDerivative;

/**
 * A322192 G.f.: exp( Sum_{n&gt;=1} A322191(n)*x^n/n ), where A322191(n) is the coefficient of x^n*y^n/n in log( Product_{n&gt;=1} 1/(1 - (x^(2*n) - y^(2*n))/(x - y)) ).
 * @author Gregory Morse
 */
public class A322192 extends FromLogDerivative {

  /** Construct the sequence. */
  public A322192() {
    super(new A322191());
  }
}
