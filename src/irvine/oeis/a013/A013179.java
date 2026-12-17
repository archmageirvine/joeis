package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013179 cos(arctanh(x)+arctan(x))=1-4/2!*x^2+16/4!*x^4-640/6!*x^6+21760/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013179 extends EgfSequence {

  /** Construct the sequence. */
  public A013179() {
    super(0, 2, "cos((atanh(x)+atan(x)))");
  }
}
