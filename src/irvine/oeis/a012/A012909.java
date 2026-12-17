package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012909 sec(arcsin(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+107/4!*x^4-490/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012909 extends EgfSequence {

  /** Construct the sequence. */
  public A012909() {
    super(0, "sec((asin(x)+log(1+x)))");
  }
}
