package irvine.oeis.a386;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A386666 G.f. A(x) satisfies: A(x)^2 = A( x^2 + 4*A(x)^3 ).
 * @author Gregory Morse
 */
public class A386666 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A386666() {
    super(2, 2, new int[] {4, 1, 3});
  }
}
