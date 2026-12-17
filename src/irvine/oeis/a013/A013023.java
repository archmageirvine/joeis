package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013023 sec(sinh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+107/4!*x^4-490/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013023 extends EgfSequence {

  /** Construct the sequence. */
  public A013023() {
    super(0, "sec((sinh(x)+log(1+x)))");
  }
}
