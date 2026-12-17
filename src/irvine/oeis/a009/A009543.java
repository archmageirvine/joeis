package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009543 Expansion of e.g.f.: sin(x)*exp(tan(x)).
 * @author Sean A. Irvine
 */
public class A009543 extends EgfSequence {

  /** Construct the sequence. */
  public A009543() {
    super(0, "exp(tan(x))*sin(x)");
  }
}
