package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013563 Expansion of e.g.f. arctan(log(x+1)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013563 extends EgfSequence {

  /** Construct the sequence. */
  public A013563() {
    super(1, "atan((log(1+x)/exp(x)))");
  }
}
