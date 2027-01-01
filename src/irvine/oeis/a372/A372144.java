package irvine.oeis.a372;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A372144 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 0, a(n+1), a(2*n+1) and a(2*n+2) have a common prime factor.
 * @author Gregory Morse
 */
public class A372144 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A372144() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    if (n <= 2) {
      return true;
    }
    final int parent = term((n + 1) / 2);
    return Functions.GCD.i((n & 1) == 0 ? Functions.GCD.i(parent, term(n - 1)) : parent, k) > 1;
  }
}
