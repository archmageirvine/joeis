package irvine.oeis.a271;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A271934 G.f. A(x) satisfies: A(x) = A( x^3 + 6*x*A(x)^3 )^(1/3), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A271934 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A271934() {
    super(3, 3, new int[] {6, 1, 3});
  }
}
