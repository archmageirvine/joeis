package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A291588 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0 and k &gt;= 0, gcd(a(n), a(n + 2^k)) = 1.
 * @author Gregory Morse
 */
public class A291588 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A291588() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    for (long d = 1; d < n; d *= 2) {
      if (Functions.GCD.i(term(n - (int) d), k) != 1) {
        return false;
      }
    }
    return true;
  }
}
