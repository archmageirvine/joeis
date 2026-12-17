package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013100 cosh(arcsinh(x)+tan(x))=1+4/2!*x^2+24/4!*x^4+534/6!*x^6+16520/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013100 extends EgfSequence {

  /** Construct the sequence. */
  public A013100() {
    super(0, 2, "cosh((asinh(x)+tan(x)))");
  }
}
