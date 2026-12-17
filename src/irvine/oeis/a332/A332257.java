package irvine.oeis.a332;

import irvine.oeis.gf.EgfSequence;

/**
 * A332257 E.g.f.: (1 - sinh(x)) / (1 - 2*sinh(x)).
 *
 * E.g.f.: (1 - sinh(x)) / (1 - 2*sinh(x))
 * @author Georg Fischer
 */
public class A332257 extends EgfSequence {

  /** Construct the sequence. */
  public A332257() {
    super(0, "(1-sinh(x))/(1-(2*sinh(x)))");
  }
}
