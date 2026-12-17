package irvine.oeis.a001;

import irvine.oeis.gf.GfSequence;

/**
 * A001796 Coefficient of P_1(x) in the Legendre expansion of x^n.
 * @author Sean A. Irvine
 */
public class A001796 extends GfSequence {

  /** Construct the sequence. */
  public A001796() {
    super(0, "sqrt((2/(1+sqrt(1-4*x)))^3)");
  }
}
