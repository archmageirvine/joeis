package irvine.oeis.a062;

import irvine.oeis.gf.EgfSequence;

/**
 * A062162 Boustrophedon transform of (-1)^n.
 *
 * E.g.f.: exp(-x)*(tan(x) + sec(x))
 * @author Georg Fischer
 */
public class A062162 extends EgfSequence {

  /** Construct the sequence. */
  public A062162() {
    super(0, "exp((-x))*(tan(x)+sec(x))");
  }
}
