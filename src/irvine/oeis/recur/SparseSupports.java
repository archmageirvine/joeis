package irvine.oeis.recur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.IntToLongFunction;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * Adapts an increasing stream of additive summands for sparse coefficient computations.
 * @author Gregory Morse
 */
public final class SparseSupports {

  private SparseSupports() { }

  /**
   * Return the distinct terms of a nondecreasing nonnegative sequence by index.
   * @param sequence the underlying sequence
   * @return indexed support, starting at index zero
   */
  public static IntToLongFunction of(final Sequence sequence) {
    final List<Long> terms = new ArrayList<>();
    return k -> {
      while (terms.size() <= k) {
        final long previous = terms.isEmpty() ? -1 : terms.get(terms.size() - 1);
        if (previous == Long.MAX_VALUE) {
          return previous;
        }
        final Z next = sequence.next();
        final long value = next == null || next.bitLength() > 63 ? Long.MAX_VALUE : next.longValue();
        if (value != previous) {
          terms.add(value);
        }
      }
      return terms.get(k);
    };
  }
}
