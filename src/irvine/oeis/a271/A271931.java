package irvine.oeis.a271;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A271931 G.f. A(x) satisfies: A(x) = A( x^5 + 5*x*A(x)^5 )^(1/5), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A271931 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A271931() {
    super(5, 5, new int[] {5, 1, 5});
  }
}
