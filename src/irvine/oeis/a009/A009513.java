package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009513 sin(tan(x)*sin(x))=2/2!*x^2+4/4!*x^4-58/6!*x^6-1976/8!*x^8...
 * @author Sean A. Irvine
 */
public class A009513 extends EgfSequence {

  /** Construct the sequence. */
  public A009513() {
    super(0, 2, "sin(tan(x)*sin(x))");
  }
}
