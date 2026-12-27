package irvine.oeis.a257;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A257299 Numbers n for which each of the digits 0-9 appears exactly once as first digit in the orbit of n under iterations of n -&gt; (first digit of n)*(n with first digit removed) until a single digit is reached; no leading zeros allowed.
 * @author Georg Fischer, Gregory Morse
 */
public class A257299 extends FiniteSequence {

  // Reverse each step by prepending an unused digit d to the quotient n/d.
  private static void search(final TreeSet<Z> terms, final long n, final int unused) {
    if (unused == 0) {
      terms.add(Z.valueOf(n));
    } else {
      for (int d = 1; d <= 9; ++d) {
        if ((unused & (1 << d)) != 0 && n % d == 0) {
          final long q = n / d;
          long place = 10;
          while (place <= q) {
            place *= 10;
          }
          search(terms, d * place + q, unused ^ (1 << d));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A257299() {
    super(1, FINITE, new Z[0]);
    final TreeSet<Z> terms = new TreeSet<>();
    search(terms, 0, 0x3FE);
    for (final Z n : terms) {
      add(n);
    }
  }
}
