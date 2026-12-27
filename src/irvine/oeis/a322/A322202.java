package irvine.oeis.a322;

import irvine.oeis.transform.FromLogDerivative;

/**
 * A322202 G.f.: exp( Sum_{n&gt;=1} A322201(n)*x^n/n ), where A322201(n) is the coefficient of x^n*y^n/(2*n) in Sum_{n&gt;=1} -log(1 - (x^n + y^n)).
 * @author Gregory Morse
 */
public class A322202 extends FromLogDerivative {

  /** Construct the sequence. */
  public A322202() {
    super(new A322201().skip());
  }
}
