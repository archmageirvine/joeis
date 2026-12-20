package irvine.oeis.a005;

import irvine.oeis.gf.IntegerGfSequence;

/**
 * A005797 Expansion of Jacobi nome q in terms of parameter m/16.
 * @author Sean A. Irvine
 */
public class A005797 extends IntegerGfSequence {

  /** Construct the sequence. */
  public A005797() {
    super(0, "reversion(x*(A010815(x)*A010815(x^4)^2/A010815(x^2)^3)^8)");
  }
}
