package irvine.oeis.a392;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A392525 G.f. satisfies: A(x) = A( x^3 + 15*x*A(x)^3 )^(1/3), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A392525 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A392525() {
    super(3, 3, new int[] {15, 1, 3});
  }
}
