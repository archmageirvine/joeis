package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013239 sinh(log(x+1)-tan(x)) = -1/2!*x^2 - 6/4!*x^4 + 8/5!*x^5 - 135/6!*x^6 + ...
 * @author Sean A. Irvine
 */
public class A013239 extends EgfSequence {

  /** Construct the sequence. */
  public A013239() {
    super(0, "sinh((log(1+x)-tan(x)))");
  }
}
