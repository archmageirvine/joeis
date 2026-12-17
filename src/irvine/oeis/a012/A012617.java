package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012617 E.g.f.: tanh(arcsinh(x)*tan(x)) = 2/2!*x^2+4/4!*x^4-130/6!*x^6-6232/8!*x^8...
 * @author Sean A. Irvine
 */
public class A012617 extends EgfSequence {

  /** Construct the sequence. */
  public A012617() {
    super(1, 2, "tanh((asinh(x)*tan(x)))");
  }
}
