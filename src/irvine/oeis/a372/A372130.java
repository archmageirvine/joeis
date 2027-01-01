package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A372130 Lexicographically earliest sequence of distinct positive integers such  that for any n &gt; 0, a(n), a(2*n) and a(2*n+1) have distinct prime factors.
 * @author Gregory Morse
 */
public class A372130 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A372130() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return n == 1 || (Functions.GCD.i(term(n / 2), k) == 1 && ((n & 1) == 0 || Functions.GCD.i(term(n - 1), k) == 1));
  }
}
