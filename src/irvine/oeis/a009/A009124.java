package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009124 Expansion of e.g.f. cosh(log(1+sinh(x))).
 * @author Sean A. Irvine
 */
public class A009124 extends EgfSequence {

  /** Construct the sequence. */
  public A009124() {
    super(0, "cosh(log(1+sinh(x)))");
  }
}
