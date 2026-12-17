package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009164 Expansion of cosh(tan(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A009164 extends EgfSequence {

  /** Construct the sequence. */
  public A009164() {
    super(0, 2, "cosh((tan(x)*sin(x)))");
  }
}
