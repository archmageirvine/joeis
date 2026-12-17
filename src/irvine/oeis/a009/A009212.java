package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009212 E.g.f. exp(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009212 extends EgfSequence {

  /** Construct the sequence. */
  public A009212() {
    super(0, "exp(sin(x)*exp(x))");
  }
}
