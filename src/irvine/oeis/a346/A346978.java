package irvine.oeis.a346;

import irvine.oeis.gf.EgfSequence;

/**
 * A346978 Expansion of e.g.f. 1 / sqrt(1 + 2 * log(1 - x)).
 *
 * E.g.f.: 1 / sqrt(1 + 2 * log(1 - x))
 * @author Georg Fischer
 */
public class A346978 extends EgfSequence {

  /** Construct the sequence. */
  public A346978() {
    super(0, "1/sqrt((1+(2*log((1-x)))))");
  }
}
