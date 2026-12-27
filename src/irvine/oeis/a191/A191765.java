package irvine.oeis.a191;

import irvine.oeis.FilterPositionSequence;
import irvine.oeis.IntersectionSequence;
import irvine.oeis.SumOfLikePowersSequence;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A191765 Integers that are a sum of two nonzero triangular numbers and also the sum of two nonzero square numbers.
 * @author Gregory Morse
 */
public class A191765 extends IntersectionSequence {

  /** Construct the sequence. */
  public A191765() {
    super(new FilterPositionSequence(1, 0,
      new SparseAdditiveCounts(0, false, k -> (k + 1L) * (k + 2L) / 2, k -> (k + 1L) * (k + 2L) / 2), k -> k.signum() > 0),
      new SumOfLikePowersSequence(2, 2, 2, false));
  }
}
