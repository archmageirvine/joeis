package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112125 G.f. A(x) satisfies A(A(A(..(A(x))..))) = B(x) (12th self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3,..,12}, with B(0) = 0.
 * B(x) consist only of numbers {1,2,3,..,12}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112125 extends CompositionResidues {

  /** Construct the sequence. */
  public A112125() {
    super(12, false);
  }
}
