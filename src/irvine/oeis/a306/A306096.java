package irvine.oeis.a306;

import irvine.math.partition.PlanePartitionLayers;
import irvine.oeis.LambdaSequence;

/**
 * A306096 Number of plane partitions of n where parts are colored in (at most) 6 colors.
 * @author Gregory Morse
 */
public class A306096 extends LambdaSequence {
  /** Construct the sequence. */
  public A306096() {
    this(new PlanePartitionLayers());
  }

  private A306096(final PlanePartitionLayers counts) {
    super(0, n -> counts.colored(Math.toIntExact(n), 6));
  }
}
