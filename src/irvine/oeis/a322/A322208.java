package irvine.oeis.a322;

import irvine.oeis.transform.FromLogDerivative;

/**
 * A322208 G.f.: exp( Sum_{n&gt;=1} A322207(n)*x^n/n ), where A322207(n) is the coefficient of x^(3*n)*y^n/n in Sum_{n&gt;=1} -log(1 - (x^n + y^n)).
 * @author Gregory Morse
 */
public class A322208 extends FromLogDerivative {

  /** Construct the sequence. */
  public A322208() {
    super(new A322207());
  }
}
