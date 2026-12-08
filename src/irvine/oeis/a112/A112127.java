package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112127 G.f. A(x) satisfies A(A(A(..(A(x))..))) = B(x) (13th self-COMPOSE of A) such that the coefficients of B(x) consist only of numbers {1,2,3,..,13}, with B(0) = 0.
 * B(x) consist only of numbers {1,2,3,..,13}, with B(0) = 0.
 * @author Gregory Morse
 */
public class A112127 extends CompositionResidues {

  /** Construct the sequence. */
  public A112127() {
    super(13, false);
  }
}
