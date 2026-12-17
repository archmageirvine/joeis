package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013286 cos(log(x+1)-tanh(x))=1-3/4!*x^4+40/5!*x^5-250/6!*x^6+1008/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013286 extends EgfSequence {

  /** Construct the sequence. */
  public A013286() {
    super(0, "cos((log(1+x)-tanh(x)))");
  }
}
