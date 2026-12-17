package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012109 sec(arcsin(sinh(x)))=1+1/2!*x^2+13/4!*x^4+421/6!*x^6+26713/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012109 extends EgfSequence {

  /** Construct the sequence. */
  public A012109() {
    super(0, 2, "sec(asin(sinh(x)))");
  }
}
