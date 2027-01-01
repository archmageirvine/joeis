package irvine.oeis.a093;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a005.A005117;
import irvine.util.Permutation;

/**
 * A093501 Numbers whose digit permutations are all squarefree numbers.
 * @author Gregory Morse
 */
public class A093501 extends FilterSequence {

  /** Construct the sequence. */
  public A093501() {
    super(1, new A005117(), n -> {
      final Permutation perm = Permutation.permuter(n);
      int[] digits;
      while ((digits = perm.next()) != null) {
        if (!Predicates.SQUARE_FREE.is(Permutation.permToZ(digits))) {
          return false;
        }
      }
      return true;
    });
  }
}
