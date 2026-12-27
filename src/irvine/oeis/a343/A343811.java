package irvine.oeis.a343;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Permutation;

/**
 * A343811 Triangular numbers k such that every permutation of the digits of k is a triangular number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A343811 extends FiniteSequence {

  /** Construct the sequence. */
  public A343811() {
    super(1, FINITE, new int[0]);
    // Schoenfield's argument in A343811 bounds the possible terms by 666.
    for (int k = 0; k * (k + 1) / 2 <= 666; ++k) {
      final int n = k * (k + 1) / 2;
      if (is(n)) {
        add(Z.valueOf(n));
      }
    }
  }

  private static boolean is(final int n) {
    final Permutation perm = Permutation.permuter(n);
    int[] digits;
    while ((digits = perm.next()) != null) {
      int value = 0;
      for (final int digit : digits) {
        value = 10 * value + digit;
      }
      if (!Predicates.TRIANGULAR.is(value)) {
        return false;
      }
    }
    return true;
  }
}
