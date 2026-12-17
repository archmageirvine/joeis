package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013421 exp(arcsin(x)-tanh(x))=1+3/3!*x^3-7/5!*x^5+90/6!*x^6+497/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013421 extends EgfSequence {

  /** Construct the sequence. */
  public A013421() {
    super(0, "exp((asin(x)-tanh(x)))");
  }
}
