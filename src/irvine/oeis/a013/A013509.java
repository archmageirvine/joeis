package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013509 sinh(sec(x)-sech(x))=2/2!*x^2+242/6!*x^6+438722/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013509 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013509() {
    super(0, 2, 4, "sinh((sec(x)-sech(x)))");
  }
}
