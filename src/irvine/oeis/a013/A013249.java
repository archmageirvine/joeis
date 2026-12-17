package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013249 Expansion of e.g.f. arctan(log(x+1) - arctan(x)).
 * @author Sean A. Irvine
 */
public class A013249 extends EgfSequence {

  /** Construct the sequence. */
  public A013249() {
    super(0, "atan((log(1+x)-atan(x)))");
  }
}
