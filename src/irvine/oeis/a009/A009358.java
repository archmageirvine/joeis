package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009358 Expansion of log(1+sinh(x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009358 extends EgfSequence {

  /** Construct the sequence. */
  public A009358() {
    super(0, "log(1+(sinh(x)*cosh(x)))");
  }
}
