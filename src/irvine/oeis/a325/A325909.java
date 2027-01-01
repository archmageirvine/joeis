package irvine.oeis.a325;

import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A325909 Lexicographically earliest sequence of distinct positive terms such that for any n &gt; 0, n divides Sum_{k = 1..n} (-1)^k * a(k).
 * @author Gregory Morse
 */
public class A325909 extends GreedyIndexedSequence {

  private long mSum = 0;

  /** Construct the sequence. */
  public A325909() {
    super(1, 1);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    final long sum = mSum + ((n & 1) == 0 ? k : -k);
    if (sum % n != 0) {
      return false;
    }
    mSum = sum;
    return true;
  }
}
