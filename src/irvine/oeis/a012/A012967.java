package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012967 E.g.f.: tanh(arctan(x)+log(x+1))=2*x-1/2!*x^2-16/3!*x^3+42/4!*x^4+500/5!*x^5...
 * @author Sean A. Irvine
 */
public class A012967 extends EgfSequence {

  /** Construct the sequence. */
  public A012967() {
    super(0, "tanh((atan(x)+log(1+x)))");
  }
}
