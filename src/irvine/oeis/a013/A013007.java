package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013007 sec(arctan(x)+tan(x))=1+4/2!*x^2+80/4!*x^4+4384/6!*x^6+436992/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013007 extends EgfSequence {

  /** Construct the sequence. */
  public A013007() {
    super(0, 2, "sec((atan(x)+tan(x)))");
  }
}
