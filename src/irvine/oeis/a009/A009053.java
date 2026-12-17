package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009053 Expansion of e.g.f. cos(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009053 extends EgfSequence {

  /** Construct the sequence. */
  public A009053() {
    super(0, "cos(sinh(log(1+x)))");
  }
}
