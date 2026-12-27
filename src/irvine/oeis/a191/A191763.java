package irvine.oeis.a191;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A191763 Integers that cannot be partitioned into a sum of an odd square, an even square and a triangular number.
 * @author Gregory Morse
 */
public class A191763 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A191763() {
    super(1, 1, new SparseAdditiveCounts(0, false, k -> (2L * k + 1) * (2L * k + 1), k -> 4L * k * k, k -> k * (k + 1L) / 2).skip(1), Z::isZero);
  }
}
