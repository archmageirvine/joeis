package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013493 exp(arcsinh(x)-tanh(x))=1+1/3!*x^3-7/5!*x^5+10/6!*x^6+47/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013493 extends EgfSequence {

  /** Construct the sequence. */
  public A013493() {
    super(0, "exp((asinh(x)-tanh(x)))");
  }
}
