package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013001 cos(arctan(x)+tan(x))=1-4/2!*x^2+16/4!*x^4-544/6!*x^6+25344/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013001 extends EgfSequence {

  /** Construct the sequence. */
  public A013001() {
    super(0, 2, "cos((atan(x)+tan(x)))");
  }
}
