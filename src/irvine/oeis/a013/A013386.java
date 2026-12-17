package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013386 sec(sin(x)-tanh(x))=1+10/6!*x^6-840/8!*x^8+60870/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013386 extends EgfSequence {

  /** Construct the sequence. */
  public A013386() {
    super(0, 2, "sec((sin(x)-tanh(x)))");
  }
}
