package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A165519 Integers k for which k(k+1)(k+2) is a triangular number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165519 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A165519() {
    super(1, 9, -2, k -> Z.valueOf(k).multiply(k + 1).multiply(k + 2), true);
  }
}
