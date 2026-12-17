package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013251 Expansion of e.g.f. sinh(log(x+1) - arctan(x)).
 * @author Sean A. Irvine
 */
public class A013251 extends EgfSequence {

  /** Construct the sequence. */
  public A013251() {
    super(0, "sinh((log(1+x)-atan(x)))");
  }
}
