package irvine.oeis.a291;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A291603 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0, a(n) is coprime to a(2*n) and to a(2*n+1).
 * @author Gregory Morse
 */
public class A291603 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A291603() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return n == 1 || Functions.GCD.i(term(n / 2), k) == 1;
  }
}
