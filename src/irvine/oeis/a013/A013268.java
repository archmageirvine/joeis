package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013268 sec(log(x+1)-sinh(x))=1+3/4!*x^4-10/5!*x^5+100/6!*x^6-693/7!*x^7...
 * @author Sean A. Irvine
 */
public class A013268 extends EgfSequence {

  /** Construct the sequence. */
  public A013268() {
    super(0, "sec((log(1+x)-sinh(x)))");
  }
}
