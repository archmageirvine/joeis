package irvine.oeis.a112;

import irvine.oeis.gf.CompositionResidues;

/**
 * A112106 Unique sequence of numbers {1,2,3} where g.f. A(x) satisfies A(x) = B(B(B(x))) (3rd self-COMPOSE) such that B(x) is an integer series, with A(0) = 0.
 * that B(x) is an integer series, with A(0) = 0.
 * @author Gregory Morse
 */
public class A112106 extends CompositionResidues {

  /** Construct the sequence. */
  public A112106() {
    super(3, true);
  }
}
