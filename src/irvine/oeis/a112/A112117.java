package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112117 G.f. A(x) satisfies A(A(A(..(A(x))..))) = B(x) (8th self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3,..,8}, with B(0) = 0.
 * consist only of numbers {1,2,3,..,8}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112117 extends CompositionResidues {

  /** Construct the sequence. */
  public A112117() {
    super(8, false);
  }
}
