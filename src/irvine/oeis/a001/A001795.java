package irvine.oeis.a001;

import irvine.oeis.gf.GfSequence;

/**
 * A001795 Coefficient of P_0(x) in the Legendre expansion of x^n.
 * @author Sean A. Irvine
 */
public class A001795 extends GfSequence {

  /** Construct the sequence. */
  public A001795() {
    super(0, 2, "1/(sqrt(1+x)+sqrt(1-x))");
  }
}
