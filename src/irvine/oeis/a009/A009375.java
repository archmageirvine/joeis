package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009375 Expansion of e.g.f.: log(1+tan(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009375 extends EgfSequence {

  /** Construct the sequence. */
  public A009375() {
    super(0, "log(1+(tan(x)*cosh(x)))");
  }
}
