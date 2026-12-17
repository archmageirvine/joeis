package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009586 Expansion of e.g.f. sinh(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009586 extends EgfSequence {

  /** Construct the sequence. */
  public A009586() {
    super(0, "sinh(sin(log(1+x)))");
  }
}
