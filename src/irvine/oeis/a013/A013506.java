package irvine.oeis.a013;

import irvine.oeis.gf.ShiftedEgfSequence;

/**
 * A013506 tan(sec(x) - sech(x)) = 2/2!*x^2 + 362/6!*x^6 + 1199762/10!*x^10 ...
 * @author Sean A. Irvine
 */
public class A013506 extends ShiftedEgfSequence {

  /** Construct the sequence. */
  public A013506() {
    super(0, 2, 4, "tan((sec(x)-sech(x)))");
  }
}
