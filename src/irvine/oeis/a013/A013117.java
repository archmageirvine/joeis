package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013117 exp(tanh(x)+log(x+1))=1+2*x+3/2!*x^2+2/3!*x^3-11/4!*x^4-38/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013117 extends EgfSequence {

  /** Construct the sequence. */
  public A013117() {
    super(0, "exp((tanh(x)+log(1+x)))");
  }
}
