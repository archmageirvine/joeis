package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012970 sec(arctan(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+83/4!*x^4-460/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012970 extends EgfSequence {

  /** Construct the sequence. */
  public A012970() {
    super(0, "sec((atan(x)+log(1+x)))");
  }
}
