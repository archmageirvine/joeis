package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009361 Expansion of e.g.f.: log(1+sinh(x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009361 extends EgfSequence {

  /** Construct the sequence. */
  public A009361() {
    super(0, "log(1+(sinh(x)/cos(x)))");
  }
}
