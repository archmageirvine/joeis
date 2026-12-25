package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.oeis.LambdaSequence;

/**
 * A306099 Number of plane partitions of n where parts are colored in 2 colors.
 * @author Gregory Morse
 */
public class A306099 extends LambdaSequence {
  /** Construct the sequence. */
  public A306099() {
    this(new PlanePartitionLayers());
  }

  private A306099(final PlanePartitionLayers counts) {
    super(0, n -> counts.colored(Math.toIntExact(n), 2));
  }
}
