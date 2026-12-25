package irvine.oeis.a375;

import irvine.oeis.triangle.TerminatingHypergeometricTriangle;

/**
 * A375600 Triangle read by rows: T(n, k) = n! * 3^k * hypergeom([-k], [-n], 2/3).
 * @author Gregory Morse
 */
public class A375600 extends TerminatingHypergeometricTriangle {
  /** Construct the sequence. */
  public A375600() {
    super(3, 2);
  }
}
