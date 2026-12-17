package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013515 sech(sec(x)-sech(x))=1-12/4!*x^4+1568/8!*x^8+6840768/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013515 extends EgfSequence {

  /** Construct the sequence. */
  public A013515() {
    super(0, 4, "sech((sec(x)-sech(x)))");
  }
}
