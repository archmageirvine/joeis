package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009609 sinh(tan(x)*sin(x))=2/2!*x^2+4/4!*x^4+182/6!*x^6+4744/8!*x^8...
 * @author Sean A. Irvine
 */
public class A009609 extends EgfSequence {

  /** Construct the sequence. */
  public A009609() {
    super(0, 2, "sinh(tan(x)*sin(x))");
  }
}
