package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009839 Expansion of e.g.f.: tanh(x)/cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009839 extends EgfSequence {

  /** Construct the sequence. */
  public A009839() {
    super(0, "tanh(x)/cos(log(1+x))");
  }
}
