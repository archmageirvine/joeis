package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013420 sec(arcsin(x)-arcsinh(x))=1+40/6!*x^6+108000/10!*x^10+1232000/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013420 extends EgfSequence {

  /** Construct the sequence. */
  public A013420() {
    super(0, 2, "sec((asin(x)-asinh(x)))");
  }
}
