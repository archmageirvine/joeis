package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013151 sech(tanh(x)+arctan(x))=1-4/2!*x^2+112/4!*x^4-7744/6!*x^6...
 * @author Sean A. Irvine
 */
public class A013151 extends EgfSequence {

  /** Construct the sequence. */
  public A013151() {
    super(0, 2, "sech((tanh(x)+atan(x)))");
  }
}
