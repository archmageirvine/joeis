package irvine.oeis.a047;

import irvine.oeis.gf.GfSequence;

/**
 * A047689 Numerators of coefficients in Taylor series for exp(cos(x)-1).
 * @author Sean A. Irvine
 */
public class A047689 extends GfSequence {

  /** Construct the sequence. */
  public A047689() {
    super(0, 2, "exp(cos(x)-1)");
  }
}
