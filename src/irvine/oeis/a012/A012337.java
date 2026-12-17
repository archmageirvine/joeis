package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012337 cosh(arcsin(x)*sin(x))=1+12/4!*x^4+3920/8!*x^8+120960/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012337 extends EgfSequence {

  /** Construct the sequence. */
  public A012337() {
    super(0, 2, "cosh((asin(x)*sin(x)))");
  }
}
