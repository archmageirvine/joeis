package irvine.oeis.a062;

import irvine.oeis.gf.EgfSequence;

/**
 * A062272 Boustrophedon transform of (n+1) mod 2.
 *
 * E.g.f.: (sec(x)+tan(x))cosh(x)
 * @author Georg Fischer
 */
public class A062272 extends EgfSequence {

  /** Construct the sequence. */
  public A062272() {
    super(0, "(sec(x)+tan(x))*cosh(x)");
  }
}
