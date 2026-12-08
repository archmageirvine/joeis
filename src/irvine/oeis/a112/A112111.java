package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112111 G.f. A(x) satisfies A(A(A(A(A(x))))) = B(x) (5th self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3,4,5}, with B(0) = 0.
 * consist only of numbers {1,2,3,4,5}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112111 extends CompositionResidues {

  /** Construct the sequence. */
  public A112111() {
    super(5, false);
  }
}
