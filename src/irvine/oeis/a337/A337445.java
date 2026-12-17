package irvine.oeis.a337;

import irvine.oeis.gf.EgfSequence;

/**
 * A337445 E.g.f.: 1 / ((sec(x) + tan(x)) * (1 - x)).
 *
 * E.g.f.: 1 / ((sec(x) + tan(x)) * (1 - x))
 * @author Georg Fischer
 */
public class A337445 extends EgfSequence {

  /** Construct the sequence. */
  public A337445() {
    super(0, "1/((sec(x)+tan(x))*(1-x))");
  }
}
