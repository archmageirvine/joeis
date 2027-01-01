package irvine.oeis.a351;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.PrimeSignatureFilterSequence;

/**
 * A351294 Numbers whose multiset of prime factors has at least one permutation with all distinct run-lengths.
 * @author Gregory Morse
 */
public class A351294 extends PrimeSignatureFilterSequence {

  // Split each multiplicity into globally distinct run lengths. The runs
  // can be interleaved iff no letter has more runs than all the others plus one.
  private static boolean search(final int[] e, final int i, final int left, final int min, final Z used, final int runs, final int max) {
    if (left == 0) {
      final int longest = Math.max(max, runs);
      if (i + 1 == e.length) {
        return 2 * longest <= used.bitCount() + 1;
      }
      return search(e, i + 1, e[i + 1], 1, used, 0, longest);
    }
    for (int k = min; k <= left; ++k) {
      if (!used.testBit(k) && search(e, i, left - k, k + 1, used.setBit(k), runs + 1, max)) {
        return true;
      }
    }
    return false;
  }

  private static boolean possible(final int[] e) {
    return e.length < 2 || (e.length * (e.length + 1) / 2 <= Arrays.stream(e).sum() && search(e, 0, e[0], 1, Z.ZERO, 0, 0));
  }

  /**
   * Construct the sequence.
   * @param possible require the existence of a permutation with distinct run lengths
   */
  protected A351294(final boolean possible) {
    super(e -> possible(e) == possible);
  }

  /** Construct the sequence. */
  public A351294() {
    this(true);
  }
}
