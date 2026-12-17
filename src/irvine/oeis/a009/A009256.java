package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009256 Expansion of e.g.f. exp(tan(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009256 extends EgfSequence {

  /** Construct the sequence. */
  public A009256() {
    super(0, 2, "exp((tan(x)^2))");
  }
}
