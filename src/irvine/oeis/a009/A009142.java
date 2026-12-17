package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009142 Expansion of e.g.f. cosh(sin(sin(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009142 extends EgfSequence {

  /** Construct the sequence. */
  public A009142() {
    super(0, 2, "cosh(sin(sin(x)))");
  }
}
