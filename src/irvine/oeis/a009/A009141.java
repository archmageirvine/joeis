package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009141 Expansion of e.g.f. cosh(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009141 extends EgfSequence {

  /** Construct the sequence. */
  public A009141() {
    super(0, "cosh(sin(log(1+x)))");
  }
}
