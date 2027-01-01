package irvine.oeis.a370;

import irvine.math.function.Functions;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A370843 Lexicographically earliest sequence of distinct positive integers such that for any n &gt; 1, a(n) is neither coprime to a(2*n) nor to a(2*n+1).
 * @author Gregory Morse
 */
public class A370843 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A370843() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return n <= 3 || Functions.GCD.i(term(n / 2), k) > 1;
  }
}
