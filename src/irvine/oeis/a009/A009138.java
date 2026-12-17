package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009138 Expansion of e.g.f.: cosh(log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009138 extends EgfSequence {

  /** Construct the sequence. */
  public A009138() {
    super(0, "cosh((log(1+x)/cosh(x)))");
  }
}
