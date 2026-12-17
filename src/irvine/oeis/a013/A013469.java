package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013469 exp(cos(x)-cosh(x))=1-2/2!*x^2+12/4!*x^4-122/6!*x^6+1792/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013469 extends EgfSequence {

  /** Construct the sequence. */
  public A013469() {
    super(0, 2, "exp((cos(x)-cosh(x)))");
  }
}
