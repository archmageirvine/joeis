package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013244 sec(log(x+1)-tan(x))=1+3/4!*x^4+90/6!*x^6-168/7!*x^7+5145/8!*x^8...
 * @author Sean A. Irvine
 */
public class A013244 extends EgfSequence {

  /** Construct the sequence. */
  public A013244() {
    super(0, "sec((log(1+x)-tan(x)))");
  }
}
