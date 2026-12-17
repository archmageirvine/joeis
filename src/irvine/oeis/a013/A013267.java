package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013267 cosh(log(x+1)-sinh(x))=1+3/4!*x^4-10/5!*x^5+100/6!*x^6-693/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013267 extends EgfSequence {

  /** Construct the sequence. */
  public A013267() {
    super(0, "cosh((log(1+x)-sinh(x)))");
  }
}
