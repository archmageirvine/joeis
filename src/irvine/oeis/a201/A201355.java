package irvine.oeis.a201;

import irvine.oeis.gf.EgfSequence;

/**
 * A201355 Expansion of e.g.f.: 3*exp(3*x) / (4 - exp(3*x)).
 *
 * E.g.f.: 3*exp(3*x) / (4 - exp(3*x))
 * @author Georg Fischer
 */
public class A201355 extends EgfSequence {

  /** Construct the sequence. */
  public A201355() {
    super(0, "(3*exp((3*x)))/(4-exp((3*x)))");
  }
}
