package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012462 Arcsinh(arctan(x)^2) = 2/2!*x^2 - 16/4!*x^4 + 248/6!*x^6 - 3456/8!*x^8 + ...
 * @author Sean A. Irvine
 */
public class A012462 extends EgfSequence {

  /** Construct the sequence. */
  public A012462() {
    super(0, 2, "asinh((atan(x)^2))");
  }
}
