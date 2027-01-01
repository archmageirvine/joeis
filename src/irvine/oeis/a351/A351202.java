package irvine.oeis.a351;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PrimeIndexChoices;
import irvine.util.Permutation;

/**
 * A351202 Number of permutations of the multiset of prime factors of n (or ordered prime factorizations of n) with all distinct runs.
 * @author Gregory Morse
 */
public class A351202 extends LambdaSequence {

  private static boolean distinctRuns(final int[] p) {
    final Set<Long> runs = new HashSet<>();
    for (int i = 0; i < p.length; ) {
      final int start = i++;
      while (i < p.length && p[i] == p[start]) {
        ++i;
      }
      if (!runs.add(((long) p[start] << 32) + i - start)) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A351202() {
    super(1, n -> {
      final Permutation perm = new Permutation(PrimeIndexChoices.indices(n));
      long count = 0;
      int[] pi;
      while ((pi = perm.next()) != null) {
        if (distinctRuns(pi)) {
          ++count;
        }
      }
      return Z.valueOf(count);
    });
  }
}
