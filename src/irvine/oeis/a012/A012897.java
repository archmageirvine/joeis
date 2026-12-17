package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012897 sec(sin(x)+log(x+1))=1+4/2!*x^2-6/3!*x^3+91/4!*x^4-470/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012897 extends EgfSequence {

  /** Construct the sequence. */
  public A012897() {
    super(0, "sec((sin(x)+log(1+x)))");
  }
}
