package irvine.oeis.a374;

import irvine.oeis.triangle.TerminatingHypergeometricTriangle;

/**
 * A374427 Triangle read by rows: T(n, k) = n! * 2^k * hypergeom([-k], [-n], -1/2).
 * @author Gregory Morse
 */
public class A374427 extends TerminatingHypergeometricTriangle {
  /** Construct the sequence. */
  public A374427() {
    super(2, -1);
  }
}
