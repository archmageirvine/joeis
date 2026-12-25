package irvine.oeis.a378;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A378263 G.f. A(x) satisfies A(x)^3 = A( x^3 + 3*x*A(x)^3 + 3*A(x)^5 ).
 * @author Gregory Morse
 */
public class A378263 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A378263() {
    super(3, 3, new int[] {3, 1, 3}, new int[] {3, 2, 5});
  }
}
