package irvine.oeis.a059;

import irvine.oeis.gf.EgfSequence;

/**
 * A059386 Expansion of e.g.f. cosh(cosh(x)-1) (even powers only).
 *
 * E.g.f.: cosh(cosh(x)-1), even powers
 * @author Georg Fischer
 */
public class A059386 extends EgfSequence {

  /** Construct the sequence. */
  public A059386() {
    super(0, 2, "cosh((cosh(x)-1))");
  }
}
