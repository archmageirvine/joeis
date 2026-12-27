package irvine.oeis.a115;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;
import irvine.oeis.recur.SparseAdditiveCounts;

/**
 * A115176 Positive numbers that are not the sum of two squares and a positive Fibonacci number.
 * @author Gregory Morse
 */
public class A115176 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A115176() {
    super(1, 1, new SparseAdditiveCounts(0, true, k -> Functions.FIBONACCI.z(k + 2).longValueExact()).skip(1), Z::isZero);
  }
}
