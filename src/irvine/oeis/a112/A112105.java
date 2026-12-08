package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112105 G.f. A(x) satisfies A(A(x)) = B(x) such that the coefficients of B(x) consist of all 1's and 2's, with A(0) = 0.
 * A(0) = 0.
 * @author Gregory Morse
 */
public class A112105 extends CompositionResidues {

  /** Construct the sequence. */
  public A112105() {
    super(2, false);
  }
}
