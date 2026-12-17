package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009146 Expansion of cosh(sin(x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009146 extends EgfSequence {

  /** Construct the sequence. */
  public A009146() {
    super(0, 2, "cosh((sin(x)*cos(x)))");
  }
}
