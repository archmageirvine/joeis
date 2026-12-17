package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009235 E.g.f. exp( sinh(x) / exp(x) ) = exp( (1-exp(-2*x))/2 ).
 * @author Sean A. Irvine
 */
public class A009235 extends EgfSequence {

  /** Construct the sequence. */
  public A009235() {
    super(0, "exp(sinh(x)/exp(x))");
  }
}
