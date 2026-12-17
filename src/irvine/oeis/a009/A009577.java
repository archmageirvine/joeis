package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009577 Expansion of e.g.f. sinh(log(1+x))/cosh(x).
 * @author Sean A. Irvine
 */
public class A009577 extends EgfSequence {

  /** Construct the sequence. */
  public A009577() {
    super(0, "sinh(log(1+x))/cosh(x)");
  }
}
