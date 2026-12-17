package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009236 E.g.f. exp(sinh(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009236 extends EgfSequence {

  /** Construct the sequence. */
  public A009236() {
    super(0, 2, "exp((sinh(x)^2))");
  }
}
