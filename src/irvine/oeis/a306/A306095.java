package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.oeis.LambdaSequence;

/**
 * A306095 Number of plane partitions of n where parts are colored in (at most) 5 colors.
 * @author Gregory Morse
 */
public class A306095 extends LambdaSequence {
  /** Construct the sequence. */
  public A306095() {
    this(new PlanePartitionLayers());
  }

  private A306095(final PlanePartitionLayers counts) {
    super(0, n -> counts.colored(Math.toIntExact(n), 5));
  }
}
