package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.oeis.LambdaSequence;

/**
 * A306093 Number of plane partitions of n where parts are colored in 3 colors.
 * @author Gregory Morse
 */
public class A306093 extends LambdaSequence {
  /** Construct the sequence. */
  public A306093() {
    this(new PlanePartitionLayers());
  }

  private A306093(final PlanePartitionLayers counts) {
    super(0, n -> counts.colored(Math.toIntExact(n), 3));
  }
}
