package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331818 Expansion of e.g.f. exp(1 - sec(x)) (even powers only).
 *
 * E.g.f.: exp(1 - sec(x)), even powers
 * @author Georg Fischer
 */
public class A331818 extends EgfSequence {

  /** Construct the sequence. */
  public A331818() {
    super(0, 2, "exp((1-sec(x)))");
  }
}
