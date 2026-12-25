package irvine.oeis.a374;

import irvine.oeis.triangle.TerminatingHypergeometricTriangle;

/**
 * A374428 Triangle read by rows: T(n, k) = n! * 2^k * hypergeom([-k], [-n], 1/2).
 * @author Gregory Morse
 */
public class A374428 extends TerminatingHypergeometricTriangle {
  /** Construct the sequence. */
  public A374428() {
    super(2, 1);
  }
}
