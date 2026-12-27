package irvine.oeis.a165;

import irvine.math.z.Z;
import irvine.oeis.FiniteTriangularIntersection;

/**
 * A165893 Numbers n with property that n(n+2)(n+4) is a triangular number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A165893 extends FiniteTriangularIntersection {

  /** Construct the sequence. */
  public A165893() {
    super(1, 9, 0, k -> Z.valueOf(k).multiply(k + 2).multiply(k + 4), true);
  }
}
