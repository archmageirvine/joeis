package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013284 tan(log(x+1)-tanh(x)) = -1/2!*x^2+4/3!*x^3-6/4!*x^4+8/5!*x^5... .
 * @author Sean A. Irvine
 */
public class A013284 extends EgfSequence {

  /** Construct the sequence. */
  public A013284() {
    super(2, "tan((log(1+x)-tanh(x)))");
  }
}
