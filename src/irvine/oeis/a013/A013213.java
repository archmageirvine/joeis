package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013213 Expansion of e.g.f. arctan(log(x+1) - sin(x)).
 * @author Sean A. Irvine
 */
public class A013213 extends EgfSequence {

  /** Construct the sequence. */
  public A013213() {
    super(0, "atan((log(1+x)-sin(x)))");
  }
}
