package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A115177 Positive numbers that are not the sum of a triangular number, a nonnegative cube and a positive Fibonacci number.
 * @author Gregory Morse
 */
public class A115177 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A115177() {
    super(1, 1, new SparseAdditiveCounts(0, false, k -> k * (k + 1L) / 2, k -> (long) k * k * k, k -> Functions.FIBONACCI.z(k + 2).longValueExact()).skip(1), Z::isZero);
  }
}
