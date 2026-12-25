package irvine.oeis.a377;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A377252 G.f. satisfies A(x) = A( x^3 + x^3*A(x) ) / x^2.
 * @author Gregory Morse
 */
public class A377252 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A377252() {
    super(1, 3, new int[] {1, 1, 1});
  }
}
