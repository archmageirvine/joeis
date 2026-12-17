package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013375 sec(sin(x)-sinh(x))=1+40/6!*x^6+480/10!*x^10+1232000/12!*x^12...
 * @author Sean A. Irvine
 */
public class A013375 extends EgfSequence {

  /** Construct the sequence. */
  public A013375() {
    super(0, 2, "sec((sin(x)-sinh(x)))");
  }
}
