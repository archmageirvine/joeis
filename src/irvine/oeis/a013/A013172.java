package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013172 exp(arctanh(x)+tan(x))=1+2*x+4/2!*x^2+12/3!*x^3+48/4!*x^4+232/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013172 extends EgfSequence {

  /** Construct the sequence. */
  public A013172() {
    super(0, "exp((atanh(x)+tan(x)))");
  }
}
