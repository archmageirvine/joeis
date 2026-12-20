package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009815 tanh(tan(x)*sin(x))=2/2!*x^2+4/4!*x^4-178/6!*x^6-5336/8!*x^8...
 * @author Sean A. Irvine
 */
public class A009815 extends EgfSequence {

  /** Construct the sequence. */
  public A009815() {
    super(0, 2, "tanh(tan(x)*sin(x))");
  }
}
