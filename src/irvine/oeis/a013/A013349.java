package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013349 sec(sin(x)-arcsin(x))=1+40/6!*x^6+896/8!*x^8+62304/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013349 extends EgfSequence {

  /** Construct the sequence. */
  public A013349() {
    super(0, 2, "sec((sin(x)-asin(x)))");
  }
}
