package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013090 sec(arcsinh(x)+arcsin(x))=1+4/2!*x^2+80/4!*x^4+4120/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013090 extends EgfSequence {

  /** Construct the sequence. */
  public A013090() {
    super(0, 2, "sec((asinh(x)+asin(x)))");
  }
}
