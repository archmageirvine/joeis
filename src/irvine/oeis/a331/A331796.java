package irvine.oeis.a331;

import irvine.oeis.gf.EgfSequence;

/**
 * A331796 E.g.f.: (exp(x) - 1) * exp(1 - exp(x)) / (2 - exp(x)).
 *
 * E.g.f.: (exp(x) - 1) * exp(1 - exp(x)) / (2 - exp(x))
 * @author Georg Fischer
 */
public class A331796 extends EgfSequence {

  /** Construct the sequence. */
  public A331796() {
    super(0, "((exp(x)-1)*exp((1-exp(x))))/(2-exp(x))");
  }
}
