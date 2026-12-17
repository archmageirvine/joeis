package irvine.oeis.a205;

import irvine.oeis.gf.EgfSequence;

/**
 * A205572 E.g.f.: 1/(cos(x) - sinh(x)).
 *
 * E.g.f.: 1/(cos(x) - sinh(x))
 * @author Georg Fischer
 */
public class A205572 extends EgfSequence {

  /** Construct the sequence. */
  public A205572() {
    super(0, "1/(cos(x)-sinh(x))");
  }
}
