package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013149 cosh(tanh(x)+arctan(x))=1+4/2!*x^2-16/4!*x^4+64/6!*x^6+4096/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013149 extends EgfSequence {

  /** Construct the sequence. */
  public A013149() {
    super(0, 2, "cosh((tanh(x)+atan(x)))");
  }
}
