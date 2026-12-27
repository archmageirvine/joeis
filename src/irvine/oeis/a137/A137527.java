package irvine.oeis.a137;

import java.util.BitSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A137527 Lexicographically earliest subset of {0,1,...,13^2+13} that does not contain a nontrivial solution to 2a+b=2c+d (mod 13^2+13+1). Up to affine transformations, it is the unique such set with 11 elements.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A137527 extends FiniteSequence {

  private static final int MOD = 13 * 13 + 13 + 1;

  private static boolean search(final int[] set, final int k, final int start, final BitSet residues) {
    if (k == set.length) {
      return true;
    }
    for (int x = start; x <= MOD - set.length + k; ++x) {
      final BitSet next = (BitSet) residues.clone();
      next.set(3 * x % MOD);
      for (int j = 0; j < k; ++j) {
        next.set((2 * x + set[j]) % MOD);
        next.set((2 * set[j] + x) % MOD);
      }
      // Require a distinct residue for every ordered pair.
      if (next.cardinality() == (k + 1) * (k + 1)) {
        set[k] = x;
        if (search(set, k + 1, x + 1, next)) {
          return true;
        }
      }
    }
    return false;
  }

  /** Construct the sequence. */
  public A137527() {
    super(1, FINITE, new Z[0]);
    final int[] set = new int[11];
    if (!search(set, 0, 0, new BitSet())) {
      throw new IllegalStateException();
    }
    for (final int n : set) {
      add(Z.valueOf(n));
    }
  }
}
