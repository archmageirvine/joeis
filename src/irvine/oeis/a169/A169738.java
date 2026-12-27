package irvine.oeis.a169;

import java.util.TreeSet;

import irvine.math.LongUtils;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A169738 Base 10 numbers d_1 d_2 ... d_k such that the digits d_i are distinct and not zero, and Sum_{i=1..k-1} d_i^i = d_k^k.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A169738 extends FiniteSequence {

  private static void search(final TreeSet<Z> terms, final long n, final int used, final int k, final long sum) {
    for (int d = n == 0 ? 1 : 0; d < 10; ++d) {
      if ((used & (1 << d)) == 0) {
        final long next = 10 * n + d;
        final long power = LongUtils.pow(d, k);
        if (power == sum) {
          terms.add(Z.valueOf(next));
        }
        search(terms, next, used | (1 << d), k + 1, sum + power);
      }
    }
  }

  private static TreeSet<Z> terms(final boolean zero) {
    final TreeSet<Z> res = new TreeSet<>();
    search(res, 0, zero ? 0 : 1, 1, 0);
    return res;
  }

  /**
   * Construct the sequence.
   * @param zero whether zero is allowed
   */
  protected A169738(final boolean zero) {
    super(1, FINITE, terms(zero));
  }

  /** Construct the sequence. */
  public A169738() {
    this(false);
  }
}
