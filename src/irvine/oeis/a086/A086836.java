package irvine.oeis.a086;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A086836 On a 3 X 3 board, number of distinct positions of n digits (modulo rotation/reflection).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A086836 extends FiniteSequence {

  /** Construct the sequence. */
  public A086836() {
    super(1, FINITE, new Z[0]);
    for (int n = 1; n <= 9; ++n) {
      // Distinct digits can only occupy fixed cells of each symmetry.
      add(Functions.FALLING_FACTORIAL.z(9, n)
        .add(Functions.FALLING_FACTORIAL.z(3, n).multiply(4))
        .add(Functions.FALLING_FACTORIAL.z(1, n).multiply(3)).divide(8));
    }
  }
}
