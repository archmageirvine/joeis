package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013165 sec(arctanh(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+115/4!*x^4-500/5!*x^5...
 * @author Sean A. Irvine
 */
public class A013165 extends EgfSequence {

  /** Construct the sequence. */
  public A013165() {
    super(0, "sec((atanh(x)+log(1+x)))");
  }
}
