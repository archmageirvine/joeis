package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013428 sec(arcsin(x)-tanh(x))=1+90/6!*x^6-1176/8!*x^8+185094/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013428 extends EgfSequence {

  /** Construct the sequence. */
  public A013428() {
    super(0, 2, "sec((asin(x)-tanh(x)))");
  }
}
