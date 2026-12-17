package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013113 sec(arcsinh(x)+arctan(x))=1+4/2!*x^2+56/4!*x^4+1990/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013113 extends EgfSequence {

  /** Construct the sequence. */
  public A013113() {
    super(0, 2, "sec((asinh(x)+atan(x)))");
  }
}
