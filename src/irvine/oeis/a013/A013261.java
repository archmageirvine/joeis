package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013261 Expansion of e.g.f. arctan(log(x+1) - sinh(x)).
 * @author Sean A. Irvine
 */
public class A013261 extends EgfSequence {

  /** Construct the sequence. */
  public A013261() {
    super(0, "atan((log(1+x)-sinh(x)))");
  }
}
