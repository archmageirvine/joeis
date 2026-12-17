package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012662 sec(tanh(x)*exp(x))=1+1/2!*x^2+6/3!*x^3+21/4!*x^4+100/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012662 extends EgfSequence {

  /** Construct the sequence. */
  public A012662() {
    super(0, "sec((tanh(x)*exp(x)))");
  }
}
