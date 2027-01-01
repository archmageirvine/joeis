package irvine.oeis.a325;

import java.util.HashSet;
import java.util.Set;

import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A325369 Numbers with no two prime exponents appearing the same number of times in the prime signature.
 * @author Gregory Morse
 */
public class A325369 extends PrimeSignatureFilterSequence {

  /**
   * Construct the sequence.
   * @param distinct require distinct multiplicities
   * @param initial require an initial interval of multiplicities
   */
  protected A325369(final boolean distinct, final boolean initial) {
    super(e -> {
      final Set<Integer> seen = new HashSet<>();
      int max = 0;
      for (int i = 0; i < e.length; ) {
        final int start = i++;
        while (i < e.length && e[i] == e[start]) {
          ++i;
        }
        if (!seen.add(i - start) && distinct) {
          return false;
        }
        max = Math.max(max, i - start);
      }
      return !initial || max == seen.size();
    });
  }

  /** Construct the sequence. */
  public A325369() {
    this(true, false);
  }
}
