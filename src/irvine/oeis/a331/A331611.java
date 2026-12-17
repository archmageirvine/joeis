package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331611 E.g.f.: exp(1 / (2 - cosh(x)) - 1) (even powers only).
 *
 * E.g.f.: exp(1 / (2 - cosh(x)) - 1), even powers
 * @author Georg Fischer
 */
public class A331611 extends EgfSequence {

  /** Construct the sequence. */
  public A331611() {
    super(0, 2, "exp(((1/(2-cosh(x)))-1))");
  }
}
