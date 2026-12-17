package irvine.oeis.a293;

import irvine.oeis.gf.EgfSequence;

/**
 * A293987 E.g.f.: exp((1/(1-x)^8 - 1)/8).
 * @author Georg Fischer
 */
public class A293987 extends EgfSequence {

  /** Construct the sequence. */
  public A293987() {
    super(0, "exp((1/(1-x)^8-1)/8)");
  }
}
