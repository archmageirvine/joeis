package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012338 sec(arcsin(x)*sin(x))=1+12/4!*x^4+10640/8!*x^8+120960/10!*x^10...
 * @author Sean A. Irvine
 */
public class A012338 extends EgfSequence {

  /** Construct the sequence. */
  public A012338() {
    super(0, 2, "sec((asin(x)*sin(x)))");
  }
}
