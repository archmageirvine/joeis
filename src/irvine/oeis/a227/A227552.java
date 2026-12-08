package irvine.oeis.a227;

import irvine.math.function.Functions;
import irvine.oeis.LambdaSequence;
import irvine.oeis.PartitionBoundary;

/**
 * A227552 Number of partitions of n into distinct parts with maximal boundary size.
 * @author Gregory Morse
 */
public class A227552 extends LambdaSequence {

  /** Construct the sequence. */
  public A227552() {
    this(new PartitionBoundary(false));
  }

  private A227552(final PartitionBoundary triangle) {
    super(0, n -> triangle.a(n, Functions.SQRT.l(4 * n / 3)));
  }
}
