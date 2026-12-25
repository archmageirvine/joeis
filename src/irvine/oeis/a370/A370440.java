package irvine.oeis.a370;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A370440 Expansion of g.f. A(x) satisfying A(x) = A( x^3 + 3*x^2*A(x)^2 )^(1/3), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A370440 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A370440() {
    super(3, 3, new int[] {3, 1, 2});
  }
}
