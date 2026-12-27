package irvine.oeis.a322;

import irvine.oeis.transform.FromLogDerivative;

/**
 * A322188 G.f.: exp( Sum_{n&gt;=1} A322187(n)*x^n/n ), where A322187(n) is the coefficient of x^n*y^n/n in log( Product_{n&gt;=1} 1/(1 - x^(2*n-1) - y^(2*n-1)) ).
 * @author Gregory Morse
 */
public class A322188 extends FromLogDerivative {

  /** Construct the sequence. */
  public A322188() {
    super(new A322187());
  }
}
