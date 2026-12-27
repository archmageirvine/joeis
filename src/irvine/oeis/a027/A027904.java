package irvine.oeis.a027;

import java.util.ArrayList;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A027904 Terminating decimals of length n of form p/2^q using at most one of each nonzero digit.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A027904 extends FiniteSequence {

  // A suffix of length n represents q/p^n, ending in a nonzero digit.
  // Prepending d gives numerator (q + d*p^n)/(10/p) at length n+1.
  private static void search(final ArrayList<Z> counts, final int p, final int mask, final int n, final Z q, final Z power) {
    final int divisor = 10 / p;
    final int residue = (int) q.mod(divisor);
    final int step = (int) power.mod(divisor);
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      final int bit = d == 0 ? 0 : 1 << d;
      if ((mask & bit) == 0 && (residue + d * step) % divisor == 0) {
        if (counts.size() == n) {
          counts.add(Z.ZERO);
        }
        counts.set(n, counts.get(n).add(1));
        search(counts, p, mask | bit, n + 1, q.add(power.multiply(d)).divide(divisor), power.multiply(p));
      }
    }
  }

  /**
   * Construct the sequence.
   * @param p denominator prime
   */
  protected A027904(final int p) {
    super(1, FINITE, new Z[0]);
    final ArrayList<Z> counts = new ArrayList<>();
    search(counts, p, 0, 0, Z.ZERO, Z.ONE);
    for (final Z count : counts) {
      add(count);
    }
  }

  /** Construct the sequence. */
  public A027904() {
    this(2);
  }
}
