package irvine.oeis.a073;

import irvine.oeis.gf.EgfSequence;

/**
 * A073479 Expansion of e.g.f.: (1-x)^(-1-x).
 *
 * E.g.f.: (1-x)^(-1-x)
 * @author Georg Fischer
 */
public class A073479 extends EgfSequence {

  /** Construct the sequence. */
  public A073479() {
    super(0, "exp((log((1-x))*((-1)-x)))");
  }
}
