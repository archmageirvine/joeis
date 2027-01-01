package irvine.oeis.a382;

import irvine.math.predicate.Predicates;
import irvine.oeis.recur.GreedyIndexedSequence;

/**
 * A382244 Lexicographically earliest sequence of distinct nonnegative integers such that for any n &gt;= 0, n*a(n) is a triangular number (A000217).
 * @author Gregory Morse
 */
public class A382244 extends GreedyIndexedSequence {

  /** Construct the sequence. */
  public A382244() {
    super(0, 0);
  }

  @Override
  protected boolean accept(final int n, final int k) {
    return Predicates.TRIANGULAR.is((long) n * k);
  }
}
