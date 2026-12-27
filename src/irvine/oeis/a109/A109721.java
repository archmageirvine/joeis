package irvine.oeis.a109;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.oeis.a048.A048246;

/**
 * A109721 Number of different ways of selecting n nonempty cells in a 4 X 4 binary matrix, excluding all rotationally and symmetrically equivalent matrices.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A109721 extends FiniteSequence {

  /** Construct the sequence. */
  public A109721() {
    super(0, FINITE, new Z[0]);
    for (int n = 0; n <= 16; ++n) {
      // The half-turn and the two axial reflections have the same cycle structure.
      add(Z.valueOf((A048246.fixed(n, 0, 16, 0, 0) + 2 * A048246.fixed(n, 0, 4, 6, 0) + 3 * A048246.fixed(n, 0, 0, 8, 0) + 2 * A048246.fixed(n, 0, 0, 0, 4)) / 8));
    }
  }
}
