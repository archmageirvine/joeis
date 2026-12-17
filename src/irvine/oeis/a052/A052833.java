package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052833 Expansion of e.g.f.: (log(2-exp(x)))^2.
 * @author Sean A. Irvine
 */
public class A052833 extends EgfSequence {

  /** Construct the sequence. */
  public A052833() {
    super(0, "log(1+(1-exp(x)))^2");
  }
}
