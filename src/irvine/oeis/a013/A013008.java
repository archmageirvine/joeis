package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013008 sech(arctan(x)+tan(x))=1-4/2!*x^2+80/4!*x^4-4384/6!*x^6+451328/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013008 extends EgfSequence {

  /** Construct the sequence. */
  public A013008() {
    super(0, 2, "sech((atan(x)+tan(x)))");
  }
}
