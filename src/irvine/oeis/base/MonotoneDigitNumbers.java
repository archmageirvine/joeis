package irvine.oeis.base;

import java.util.ArrayList;
import java.util.List;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Numbers with strictly increasing or strictly decreasing digits in a given base.
 * @author Gregory Morse
 */
public class MonotoneDigitNumbers extends FiniteSequence {

  private static List<Z> terms(final int base, final boolean increasing) {
    final List<Z> terms = new ArrayList<>();
    for (int k = 0; k < base; ++k) {
      terms.add(Z.valueOf(k));
    }
    // Append admissible digits in order, one prefix at a time. Never extend the initial zero.
    for (int i = 1; i < terms.size(); ++i) {
      final Z prefix = terms.get(i);
      final long last = prefix.mod(base);
      final Z shifted = prefix.multiply(base);
      for (long d = increasing ? last + 1 : 0; d < (increasing ? base : last); ++d) {
        terms.add(shifted.add(d));
      }
    }
    return terms;
  }

  /**
   * Construct the sequence.
   * @param base radix
   * @param increasing true for increasing digits
   */
  protected MonotoneDigitNumbers(final int base, final boolean increasing) {
    super(1, FINITE, terms(base, increasing));
  }
}
