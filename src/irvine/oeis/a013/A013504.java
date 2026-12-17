package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013504 sin(sec(x)-sech(x))=2/2!*x^2+2/6!*x^6-176158/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013504 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013504() {
    super(0, 2, 4, "sin((sec(x)-sech(x)))");
  }
}
