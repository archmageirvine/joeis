package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112114 Unique sequence of numbers {1,2,3,...,7} where g.f. A(x) satisfies A(x) = B(B(B(..(B(x))..))) (7th self-COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * @author Gregory Morse
 */
public class A112114 extends CompositionResidues {

  /** Construct the sequence. */
  public A112114() {
    super(7, true);
  }
}
