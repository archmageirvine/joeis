package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009645 Expansion of e.g.f.: tan(log(1+x))*log(1+x).
 * @author Sean A. Irvine
 */
public class A009645 extends EgfSequence {

  /** Construct the sequence. */
  public A009645() {
    super(0, "tan(log(1+x))*log(1+x)");
  }
}
