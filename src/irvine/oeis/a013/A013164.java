package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013164 cosh(arctanh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+51/4!*x^4-180/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013164 extends EgfSequence {

  /** Construct the sequence. */
  public A013164() {
    super(0, "cosh((atanh(x)+log(1+x)))");
  }
}
