package irvine.oeis.a375;

import irvine.oeis.triangle.TerminatingHypergeometricTriangle;

/**
 * A375447 Triangle read by rows: T(n, k) = n! * 3^k * hypergeom([-k], [-n], 1/3).
 * @author Gregory Morse
 */
public class A375447 extends TerminatingHypergeometricTriangle {
  /** Construct the sequence. */
  public A375447() {
    super(3, 1);
  }
}
