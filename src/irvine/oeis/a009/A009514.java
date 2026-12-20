package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009514 sin(sinh(x)*tan(x))=2/2!*x^2+12/4!*x^4+22/6!*x^6-6888/8!*x^8...
 * @author Sean A. Irvine
 */
public class A009514 extends EgfSequence {

  /** Construct the sequence. */
  public A009514() {
    super(0, 2, "sin(sinh(x)*tan(x))");
  }
}
