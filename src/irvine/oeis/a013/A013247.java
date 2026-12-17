package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013247 Expansion of e.g.f. arcsin(log(x+1) - arctan(x)).
 * @author Sean A. Irvine
 */
public class A013247 extends EgfSequence {

  /** Construct the sequence. */
  public A013247() {
    super(0, "asin((log(1+x)-atan(x)))");
  }
}
