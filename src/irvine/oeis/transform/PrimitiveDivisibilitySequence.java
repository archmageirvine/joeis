package irvine.oeis.transform;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Predicate;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.Sequence;

/**
 * Keep the terms of an increasing positive sequence with no proper divisor in the sequence.
 * @author Gregory Morse
 */
public class PrimitiveDivisibilitySequence extends FilterSequence {

  private static Predicate<Z> primitive() {
    final Set<Z> seen = new HashSet<>();
    return n -> {
      for (final Z d : Jaguar.factor(n).divisors()) {
        if (seen.contains(d)) {
          return false;
        }
      }
      seen.add(n);
      return true;
    };
  }

  /**
   * Construct the primitive subsequence.
   * @param offset first index
   * @param seq strictly increasing sequence of positive terms
   */
  protected PrimitiveDivisibilitySequence(final int offset, final Sequence seq) {
    super(offset, seq, primitive());
  }
}
