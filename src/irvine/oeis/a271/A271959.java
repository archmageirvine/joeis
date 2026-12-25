package irvine.oeis.a271;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A271959 G.f. A(x) satisfies: A(x)^2 = A( x^2 + 2*A(x)^3 ), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A271959 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A271959() {
    super(2, 2, new int[] {2, 1, 3});
  }
}
