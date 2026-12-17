package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013425 cos(arcsin(x)-tanh(x))=1-90/6!*x^6+1176/8!*x^8-185094/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013425 extends EgfSequence {

  /** Construct the sequence. */
  public A013425() {
    super(0, 2, "cos((asin(x)-tanh(x)))");
  }
}
