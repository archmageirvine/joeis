package irvine.oeis.a167;

import irvine.oeis.a004.A004123;

/**
 * A167141 G.f.: Sum_{n&gt;=0} A004123(n)^2*log(1+x)^n/n! where 1/(1-2x) = Sum_{n&gt;=0} A004123(n)*log(1+x)^n/n!.
 * @author Gregory Morse
 */
public class A167141 extends A167139 {

  /** Construct the sequence. */
  public A167141() {
    super(new A004123());
  }
}
