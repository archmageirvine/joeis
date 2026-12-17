package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013073 Expansion of e.g.f. arctan(arcsinh(x) + log(x+1)).
 * @author Sean A. Irvine
 */
public class A013073 extends EgfSequence {

  /** Construct the sequence. */
  public A013073() {
    super(0, "atan((asinh(x)+log(1+x)))");
  }
}
