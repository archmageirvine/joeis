package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013300 -arcsinh(log(x+1)-arctanh(x))=1/2!*x^2+6/4!*x^4+105/6!*x^6+3780/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013300 extends EgfSequence {

  /** Construct the sequence. */
  public A013300() {
    super(0, 2, "asinh(atanh(x)-log(1+x))");
  }
}
