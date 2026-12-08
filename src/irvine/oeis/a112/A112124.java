package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112124 Unique sequence of numbers {1,2,3,...,12} where g.f. A(x) satisfies A(x) = B(B(B(..(B(x))..))) (12th self-COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * self-COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * @author Gregory Morse
 */
public class A112124 extends CompositionResidues {

  /** Construct the sequence. */
  public A112124() {
    super(12, true);
  }
}
