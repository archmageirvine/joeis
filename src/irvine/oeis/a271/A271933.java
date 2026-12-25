package irvine.oeis.a271;

import irvine.oeis.gf.CompositionalPowerSequence;

/**
 * A271933 G.f. A(x) satisfies: A(x) = A( x^11 + 11*x*A(x)^11 )^(1/11), with A(0)=0, A'(0)=1.
 * @author Gregory Morse
 */
public class A271933 extends CompositionalPowerSequence {

  /** Construct the sequence. */
  public A271933() {
    super(11, 11, new int[] {11, 1, 11});
  }
}
