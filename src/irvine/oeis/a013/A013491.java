package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013491 exp(sinh(x)-arctanh(x))=1-1/3!*x^3-23/5!*x^5+10/6!*x^6-719/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013491 extends EgfSequence {

  /** Construct the sequence. */
  public A013491() {
    super(0, "exp((sinh(x)-atanh(x)))");
  }
}
