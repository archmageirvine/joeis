package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013211 arcsin(log(x+1)-sin(x))=-1/2!*x^2+3/3!*x^3-6/4!*x^4+23/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013211 extends EgfSequence {

  /** Construct the sequence. */
  public A013211() {
    super(0, "asin((log(1+x)-sin(x)))");
  }
}
