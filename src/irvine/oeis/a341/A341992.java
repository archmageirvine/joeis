package irvine.oeis.a341;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A341992 Take a standard 6-sided die and concatenate the numbers that can be seen around any of the corners and sort into increasing order.
 * @author Georg Fischer, Gregory Morse
 */
public class A341992 extends FiniteSequence {

  /** Construct the sequence. */
  public A341992() {
    super(1, FINITE, new Z[0]);
    // A corner meets one face from each pair of opposite faces.
    for (int i = 1; i <= 6; ++i) {
      for (int j = 1; j <= 6; ++j) {
        if (j != i && i + j != 7) {
          for (int k = 1; k <= 6; ++k) {
            if (k != i && k != j && i + k != 7 && j + k != 7) {
              add(Z.valueOf(100L * i + 10L * j + k));
            }
          }
        }
      }
    }
  }
}
