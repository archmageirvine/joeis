package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013461 Expansion of e.g.f. exp(arctan(x)-arcsinh(x)).
 * @author Sean A. Irvine
 */
public class A013461 extends EgfSequence {

  /** Construct the sequence. */
  public A013461() {
    super(0, "exp((atan(x)-asinh(x)))");
  }
}
