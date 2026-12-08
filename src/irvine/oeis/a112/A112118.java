package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112118 Unique sequence of numbers {1,2,3,...,9} where g.f. A(x) satisfies A(x) = B(B(B(..(B(x))..))) (9th self-COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * @author Gregory Morse
 */
public class A112118 extends CompositionResidues {

  /** Construct the sequence. */
  public A112118() {
    super(9, true);
  }
}
