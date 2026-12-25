package irvine.oeis.a375;

import irvine.oeis.triangle.TerminatingHypergeometricTriangle;

/**
 * A375612 Triangle read by rows: T(n, k) = n! * 4^k * hypergeom([-k], [-n], -1/4).
 * @author Gregory Morse
 */
public class A375612 extends TerminatingHypergeometricTriangle {
  /** Construct the sequence. */
  public A375612() {
    super(4, -1);
  }
}
