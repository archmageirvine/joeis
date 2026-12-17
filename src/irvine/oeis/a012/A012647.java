package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012647 sin(arcsinh(x)*sinh(x))=2/2!*x^2-80/6!*x^6-1344/8!*x^8+14848/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012647 extends EgfSequence {

  /** Construct the sequence. */
  public A012647() {
    super(0, 2, "sin((asinh(x)*sinh(x)))");
  }
}
