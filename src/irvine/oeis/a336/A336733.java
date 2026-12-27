package irvine.oeis.a336;

import java.util.TreeSet;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A336733 Positive integers which can be written in two bases smaller than 10 as mutually-reversed strings of digit(s).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A336733 extends FiniteSequence {

  private final TreeSet<Long> mTerms = new TreeSet<>();

  private void search(final int b, final int c, final long lo, final long hi, final long left, final long right, final long x, final long y) {
    if (lo > hi) {
      if (x == y) {
        mTerms.add(x);
      }
      return;
    }
    // Choose the most significant unassigned digit of the smaller
    // partial value. Neither side can catch up beyond its upper bound.
    if ((x < y && y - x >= hi * b) || (y < x && x - y >= right * c)) {
      return;
    }
    for (int d = x == 0 || left == 1 ? 1 : 0; d < b; ++d) {
      if (x < y) {
        search(b, c, lo, hi / b, left * c, right, x + d * hi, y + d * left);
      } else {
        search(b, c, lo * b, hi, left, right / c, x + d * lo, y + d * right);
      }
    }
  }

  /** Construct the sequence. */
  public A336733() {
    super(1, FINITE, new int[0]);
    for (int b = 2; b < 9; ++b) {
      for (int c = b + 1; c <= 9; ++c) {
        for (long u = 1, v = 1; v < b * u; u *= b, v *= c) {
          search(b, c, 1, u, 1, v, 0, 0);
        }
      }
    }
    mTerms.forEach(k -> add(Z.valueOf(k)));
    mTerms.clear();
  }
}
