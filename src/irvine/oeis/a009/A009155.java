package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009155 Expansion of cosh(sinh(x)*sin(x)).
 * @author Sean A. Irvine
 */
public class A009155 extends EgfSequence {

  /** Construct the sequence. */
  public A009155() {
    super(0, 4, "cosh((sinh(x)*sin(x)))");
  }
}
