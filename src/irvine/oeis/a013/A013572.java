package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013572 Expansion of e.g.f. of exp(arcsinh(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013572 extends EgfSequence {

  /** Construct the sequence. */
  public A013572() {
    super(0, "exp((asinh(x)/exp(x)))");
  }
}
