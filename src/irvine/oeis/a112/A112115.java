package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112115 G.f. A(x) satisfies A(A(A(..(A(x))..))) = B(x) (7th self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3,..,7}, with B(0) = 0.
 * consist only of numbers {1,2,3,..,7}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112115 extends CompositionResidues {

  /** Construct the sequence. */
  public A112115() {
    super(7, false);
  }
}
