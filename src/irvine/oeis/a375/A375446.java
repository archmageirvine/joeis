package irvine.oeis.a375;

import irvine.oeis.triangle.TerminatingHypergeometricTriangle;

/**
 * A375446 Triangle read by rows: T(n, k) = n! * 3^k * hypergeom([-k], [-n], -1/3).
 * @author Gregory Morse
 */
public class A375446 extends TerminatingHypergeometricTriangle {
  /** Construct the sequence. */
  public A375446() {
    super(3, -1);
  }
}
