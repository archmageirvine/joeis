package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012922 sec(arcsin(x)+sin(x))=1+4/2!*x^2+80/4!*x^4+4024/6!*x^6+380544/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012922 extends EgfSequence {

  /** Construct the sequence. */
  public A012922() {
    super(0, 2, "sec((asin(x)+sin(x)))");
  }
}
