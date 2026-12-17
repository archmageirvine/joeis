package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331617 E.g.f.: exp(1 / (1 - arctan(x)) - 1).
 *
 * E.g.f.: exp(1 / (1 - arctan(x)) - 1)
 * @author Georg Fischer
 */
public class A331617 extends EgfSequence {

  /** Construct the sequence. */
  public A331617() {
    super(0, "exp(((1/(1-atan(x)))-1))");
  }
}
