package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331610 Expansion of e.g.f.: exp(1 / (1 - tan(x)) - 1).
 *
 * E.g.f.: exp(sin(x) / (cos(x) - sin(x)))
 * @author Georg Fischer
 */
public class A331610 extends EgfSequence {

  /** Construct the sequence. */
  public A331610() {
    super(0, "exp((sin(x)/(cos(x)-sin(x))))");
  }
}
