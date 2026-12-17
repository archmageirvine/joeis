package irvine.oeis.a062;

import irvine.oeis.gf.EgfSequence;

/**
 * A062161 Boustrophedon transform of n mod 2.
 *
 * E.g.f.: (sec(x)+tan(x))sinh(x)
 * @author Georg Fischer
 */
public class A062161 extends EgfSequence {

  /** Construct the sequence. */
  public A062161() {
    super(0, "(sec(x)+tan(x))*sinh(x)");
  }
}
