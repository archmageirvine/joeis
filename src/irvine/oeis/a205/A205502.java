package irvine.oeis.a205;

import irvine.oeis.gf.DivisorProductSum;

/**
 * A205502 G.f. satisfies: A(x) = exp( Sum_{n&gt;=1} x^n/n * Product_{d|n} A(d*x^(n/d))^d ).
 * @author Gregory Morse
 */
public class A205502 extends DivisorProductSum {

  /** Construct the sequence. */
  public A205502() {
    super(Form.IMPLICIT, false, (k, d) -> d, (k, d) -> k / d, (k, d) -> d);
  }
}
