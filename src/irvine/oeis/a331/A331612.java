package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331612 E.g.f.: exp(1 / (2 - sec(x)) - 1) (even powers only).
 *
 * E.g.f.: exp(1 / (2 - sec(x)) - 1), even powers
 * @author Georg Fischer
 */
public class A331612 extends EgfSequence {

  /** Construct the sequence. */
  public A331612() {
    super(0, 2, "exp(((1/(2-sec(x)))-1))");
  }
}
