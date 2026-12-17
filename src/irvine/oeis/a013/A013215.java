package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013215 Expansion of e.g.f. sinh(log(x+1) - sin(x)).
 * @author Sean A. Irvine
 */
public class A013215 extends EgfSequence {

  /** Construct the sequence. */
  public A013215() {
    super(0, "sinh((log(1+x)-sin(x)))");
  }
}
