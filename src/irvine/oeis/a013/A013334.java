package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013334 Expansion of e.g.f. arcsinh(exp(x) - sec(x)).
 * @author Sean A. Irvine
 */
public class A013334 extends EgfSequence {

  /** Construct the sequence. */
  public A013334() {
    super(0, "asinh((exp(x)-sec(x)))");
  }
}
