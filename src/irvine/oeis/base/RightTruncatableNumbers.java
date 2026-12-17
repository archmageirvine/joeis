package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Finite sequences in which every nonempty prefix satisfies a predicate.
 * @author Gregory Morse
 */
public class RightTruncatableNumbers extends FiniteSequence {

  private static List<Z> terms(final int base, final Predicate<Z> test) {
    final List<Z> terms = new ArrayList<>();
    terms.add(Z.ZERO); // Empty prefix
    for (int i = 0; i < terms.size(); ++i) {
      final Z prefix = terms.get(i).multiply(base);
      for (int d = prefix.isZero() ? 1 : 0; d < base; ++d) {
        final Z n = prefix.add(d);
        if (test.test(n)) {
          terms.add(n);
        }
      }
    }
    if (!test.test(Z.ZERO)) {
      terms.remove(0);
    }
    return terms;
  }

  /**
   * Construct the sequence for a finite prefix tree.
   * @param base radix
   * @param test condition on each prefix
   */
  protected RightTruncatableNumbers(final int base, final Predicate<Z> test) {
    super(1, FINITE, terms(base, test));
  }
}
