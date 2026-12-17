package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009143 Expansion of e.g.f. cosh(sin(tan(x))), even powers only.
 * @author Sean A. Irvine
 */
public class A009143 extends EgfSequence {

  /** Construct the sequence. */
  public A009143() {
    super(0, 2, "cosh(sin(tan(x)))");
  }
}
