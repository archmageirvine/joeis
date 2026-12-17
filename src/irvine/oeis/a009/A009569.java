package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009569 Expansion of e.g.f. sinh(log(1+tan(x))).
 * @author Sean A. Irvine
 */
public class A009569 extends EgfSequence {

  /** Construct the sequence. */
  public A009569() {
    super(0, "sinh(log(1+tan(x)))");
  }
}
