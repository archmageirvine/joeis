package irvine.oeis.a002;

import irvine.oeis.gf.GfSequence;

/**
 * A002551 Numerators of coefficients in Taylor series expansion of log(1+x)^2/sqrt(1+x).
 * @author Sean A. Irvine
 */
public class A002551 extends GfSequence {

  /** Construct the sequence. */
  public A002551() {
    super(1, "log(1+x)^2/sqrt(1+x)");
  }
}
