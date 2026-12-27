package irvine.oeis.a322;

import irvine.oeis.transform.FromLogDerivative;

/**
 * A322206 G.f.: exp( Sum_{n&gt;=1} A322205(n)*x^n/n ), where A322205(n) is the coefficient of x^(2*n)*y^n/n in Sum_{n&gt;=1} -log(1 - (x^n + y^n)).
 * @author Gregory Morse
 */
public class A322206 extends FromLogDerivative {

  /** Construct the sequence. */
  public A322206() {
    super(new A322205());
  }
}
