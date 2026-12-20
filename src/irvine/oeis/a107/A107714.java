package irvine.oeis.a107;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A107714 Number of elements of order n in the binary icosahedral group of order 120.
 * @author Georg Fischer
 */
public class A107714 extends FiniteSequence {

  /** Construct the sequence. */
  public A107714() {
    super(1, FINITE, new Z[0]);
    // Lift rotations of the icosahedron to its binary group. Each odd
    // order r gives lifts of orders r and 2r; half-turns lift to order 4.
    final int[] counts = new int[11];
    counts[1] = counts[2] = 1;
    counts[4] = 2 * 15; // Edge axes
    counts[3] = counts[6] = 2 * 10; // Face axes
    counts[5] = counts[10] = 4 * 6; // Vertex axes
    for (int k = 1; k < counts.length; ++k) {
      add(Z.valueOf(counts[k]));
    }
  }
}
