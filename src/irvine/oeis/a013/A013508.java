package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013508 cos(sec(x)-sech(x))=1-12/4!*x^4-5152/8!*x^8-7351872/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013508 extends EgfSequence {

  /** Construct the sequence. */
  public A013508() {
    super(0, 4, "cos((sec(x)-sech(x)))");
  }
}
