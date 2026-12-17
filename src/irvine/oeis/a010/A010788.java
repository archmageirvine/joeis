package irvine.oeis.a010;

import irvine.oeis.gf.EgfSequence;

/**
 * A010788 sin(log(cos(x)))=-1/2!*x^2-2/4!*x^4-1/6!*x^6+148/8!*x^8+...
 * @author Sean A. Irvine
 */
public class A010788 extends EgfSequence {

  /** Construct the sequence. */
  public A010788() {
    super(0, 2, "sin(log(cos(x)))");
  }
}
