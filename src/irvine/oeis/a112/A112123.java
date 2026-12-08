package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112123 G.f. A(x) satisfies A(A(A(..(A(x))..))) = B(x) (11th self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3,..,11}, with B(0) = 0.
 * B(x) consist only of numbers {1,2,3,..,11}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112123 extends CompositionResidues {

  /** Construct the sequence. */
  public A112123() {
    super(11, false);
  }
}
