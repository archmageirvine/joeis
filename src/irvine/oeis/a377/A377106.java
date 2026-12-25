package irvine.oeis.a377;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A377106 G.f. A(x) satisfies A(x)^3 = A( x^3 + 9*x*A(x)^3 ), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A377106 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A377106() {
    super(3, 3, new int[] {9, 1, 3});
  }
}
