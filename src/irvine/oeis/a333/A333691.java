package irvine.oeis.a333;

import irvine.oeis.gf.EgfSequence;

/**
 * A333691 Expansion of e.g.f. arctan(1 - sqrt(1 - x^2)) (even powers only).
 *
 * E.g.f.: atan(1 - sqrt(1 - x^2)), even powers
 * @author Georg Fischer
 */
public class A333691 extends EgfSequence {

  /** Construct the sequence. */
  public A333691() {
    super(1, 2, "atan((1-exp((log((1-x^2))*(1/2)))))");
  }
}
