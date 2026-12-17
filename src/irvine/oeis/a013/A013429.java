package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013429 sech(arcsin(x)-tanh(x))=1-90/6!*x^6+1176/8!*x^8-185094/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013429 extends EgfSequence {

  /** Construct the sequence. */
  public A013429() {
    super(0, 2, "sech((asin(x)-tanh(x)))");
  }
}
