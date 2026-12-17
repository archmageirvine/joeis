package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013398 exp(arcsin(x)-tan(x))=1-1/3!*x^3-7/5!*x^5+10/6!*x^6-47/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013398 extends EgfSequence {

  /** Construct the sequence. */
  public A013398() {
    super(0, "exp((asin(x)-tan(x)))");
  }
}
