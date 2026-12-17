package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009130 Expansion of e.g.f. cosh(log(1+x))/cos(x).
 * @author Sean A. Irvine
 */
public class A009130 extends EgfSequence {

  /** Construct the sequence. */
  public A009130() {
    super(0, "cosh(log(1+x))/cos(x)");
  }
}
