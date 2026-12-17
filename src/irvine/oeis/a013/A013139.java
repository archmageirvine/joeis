package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013139 sec(tanh(x)+tan(x))=1+4/2!*x^2+80/4!*x^4+4288/6!*x^6+426240/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013139 extends EgfSequence {

  /** Construct the sequence. */
  public A013139() {
    super(0, 2, "sec((tanh(x)+tan(x)))");
  }
}
