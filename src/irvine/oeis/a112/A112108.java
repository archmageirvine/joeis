package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112108 Unique sequence of numbers {1,2,3,4} where g.f. A(x) satisfies A(x) = B(B(B(B(x)))) (4th self-COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * such that B(x) is an integer series, with A(0) = 0.
 * @author Gregory Morse
 */
public class A112108 extends CompositionResidues {

  /** Construct the sequence. */
  public A112108() {
    super(4, true);
  }
}
