package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013458 cos(tan(x)-arctanh(x))=1-8064/10!*x^10-2838528/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013458 extends EgfSequence {

  /** Construct the sequence. */
  public A013458() {
    super(0, 2, "cos((tan(x)-atanh(x)))");
  }
}
