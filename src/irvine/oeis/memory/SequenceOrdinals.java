package irvine.oeis.memory;

import irvine.math.z.Z;
import irvine.oeis.Sequence;

/**
 * One-based indexing and rank queries for a strictly increasing sequence.
 * @author Gregory Morse
 */
public final class SequenceOrdinals {

  private final MemorySequence mTerms;

  /**
   * Construct the index.
   * @param sequence strictly increasing, infinite sequence
   */
  public SequenceOrdinals(final Sequence sequence) {
    mTerms = MemorySequence.cachedSequence(sequence);
  }

  /**
   * Look up a term by one-based ordinal.
   * @param index one-based ordinal
   * @return the corresponding term
   */
  public Z at(final Z index) {
    return at(index.intValueExact());
  }

  private Z at(final int index) {
    return mTerms.a((long) index - 1 + mTerms.getOffset());
  }

  /**
   * Count terms not exceeding the given value.
   * @param value bound on terms
   * @return number of terms not exceeding value
   */
  public Z count(final Z value) {
    int lo = 0;
    int hi = 1;
    while (at(hi).compareTo(value) <= 0) {
      lo = hi;
      hi = Math.multiplyExact(hi, 2);
    }
    while (hi - lo > 1) {
      final int mid = lo + (hi - lo) / 2;
      if (at(mid).compareTo(value) <= 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    return Z.valueOf(lo);
  }
}
