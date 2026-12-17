package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013226 cos(log(x+1)-arcsin(x))=1-3/4!*x^4+10/5!*x^5-100/6!*x^6+525/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013226 extends EgfSequence {

  /** Construct the sequence. */
  public A013226() {
    super(0, "cos((log(1+x)-asin(x)))");
  }
}
