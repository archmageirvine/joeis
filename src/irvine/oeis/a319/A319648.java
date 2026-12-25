package irvine.oeis.a319;

import irvine.math.partition.PlanePartitionLayers;
import irvine.oeis.LambdaSequence;

/**
 * A319648 Total number of parts in all plane partitions of n.
 * @author Gregory Morse
 */
public class A319648 extends LambdaSequence {
  /** Construct the sequence. */
  public A319648() {
    this(new PlanePartitionLayers());
  }

  private A319648(final PlanePartitionLayers counts) {
    super(0, n -> counts.totalParts(Math.toIntExact(n)));
  }
}
