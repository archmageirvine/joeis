package irvine.oeis.a271;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A271932 G.f. A(x) satisfies: A(x) = A( x^7 + 7*x*A(x)^7 )^(1/7), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A271932 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A271932() {
    super(7, 7, new int[] {7, 1, 7});
  }
}
