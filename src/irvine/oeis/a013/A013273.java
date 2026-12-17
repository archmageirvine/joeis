package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013273 Expansion of e.g.f. arctan(log(x+1) - arcsinh(x)).
 * @author Sean A. Irvine
 */
public class A013273 extends EgfSequence {

  /** Construct the sequence. */
  public A013273() {
    super(0, "atan((log(1+x)-asinh(x)))");
  }
}
