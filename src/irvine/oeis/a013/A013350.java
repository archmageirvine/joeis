package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013350 sech(sin(x)-arcsin(x))=1-40/6!*x^6-896/8!*x^8-62304/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013350 extends EgfSequence {

  /** Construct the sequence. */
  public A013350() {
    super(0, 2, "sech((sin(x)-asin(x)))");
  }
}
