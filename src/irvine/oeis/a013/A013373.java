package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013373 cos(sin(x)-sinh(x))=1-40/6!*x^6-480/10!*x^10+246400/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013373 extends EgfSequence {

  /** Construct the sequence. */
  public A013373() {
    super(0, 2, "cos((sin(x)-sinh(x)))");
  }
}
