package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013303 sec(log(x+1)-arctanh(x))=1+3/4!*x^4+90/6!*x^6+5145/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013303 extends EgfSequence {

  /** Construct the sequence. */
  public A013303() {
    super(0, 2, "sec((log(1+x)-atanh(x)))");
  }
}
