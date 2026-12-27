package irvine.oeis.a263;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A263465 Values of D for which the imaginary quadratic field Q[ sqrt(-D) ] is norm-Euclidean.
 * @author Georg Fischer, Gregory Morse
 */
public class A263465 extends FiniteSequence {

  /** Construct the sequence. */
  public A263465() {
    super(1, FINITE, new Z[0]);
    // The covering radius of the integer lattice must be less than 1.
    // Its square is (D+1)/4 for a rectangle, (D+1)^2/(16D) otherwise.
    for (int d = 1; d < 16; ++d) {
      final int a = d + 1;
      if (d % 4 == 3 ? a * a < 16 * d : a < 4) {
        add(Z.valueOf(d));
      }
    }
  }
}
