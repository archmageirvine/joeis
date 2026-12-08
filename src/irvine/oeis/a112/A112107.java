package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112107 G.f. A(x) satisfies A(A(A(x))) = B(x) (3rd self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3}, with B(0) = 0.
 * only of numbers {1,2,3}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112107 extends CompositionResidues {

  /** Construct the sequence. */
  public A112107() {
    super(3, false);
  }
}
