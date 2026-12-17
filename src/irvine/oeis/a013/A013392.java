package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013392 cos(sin(x)-arctanh(x))=1-90/6!*x^6-3864/8!*x^8-326214/10!*x^10...
 * @author Sean A. Irvine
 */
public class A013392 extends EgfSequence {

  /** Construct the sequence. */
  public A013392() {
    super(0, 2, "cos((atanh(x)-sin(x)))");
  }
}
