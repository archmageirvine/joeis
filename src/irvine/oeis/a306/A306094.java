package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.oeis.LambdaSequence;

/**
 * A306094 Number of plane partitions of n where parts are colored in (at most) 4 colors.
 * @author Gregory Morse
 */
public class A306094 extends LambdaSequence {
  /** Construct the sequence. */
  public A306094() {
    this(new PlanePartitionLayers());
  }

  private A306094(final PlanePartitionLayers counts) {
    super(0, n -> counts.colored(Math.toIntExact(n), 4));
  }
}
