package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012230 sech(arctan(tanh(x)))=1-1/2!*x^2+21/4!*x^4-1101/6!*x^6+109001/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012230 extends EgfSequence {

  /** Construct the sequence. */
  public A012230() {
    super(0, 2, "sech(atan(tanh(x)))");
  }
}
