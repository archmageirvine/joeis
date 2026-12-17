package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009435 Expansion of e.g.f.: log(1+x)/cosh(x).
 * @author Sean A. Irvine
 */
public class A009435 extends EgfSequence {

  /** Construct the sequence. */
  public A009435() {
    super(0, "log(1+x)/cosh(x)");
  }
}
