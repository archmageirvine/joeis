package irvine.oeis.a370;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A370545 Expansion of g.f. A(x) satisfying A(x) = A( x^5 + 5*A(x)^6 )^(1/5).
 * @author Gregory Morse
 */
public class A370545 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A370545() {
    super(5, 5, new int[] {5, 1, 6});
  }
}
