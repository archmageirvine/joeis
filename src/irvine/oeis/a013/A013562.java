package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013562 E.g.f. arcsin(log(x+1)/exp(x)).
 * @author Sean A. Irvine
 */
public class A013562 extends EgfSequence {

  /** Construct the sequence. */
  public A013562() {
    super(0, "asin((log(1+x)/exp(x)))");
  }
}
