package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012332 cos(arcsin(x)*sin(x))=1-12/4!*x^4-560/8!*x^8-120960/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012332 extends EgfSequence {

  /** Construct the sequence. */
  public A012332() {
    super(0, 2, "cos((asin(x)*sin(x)))");
  }
}
