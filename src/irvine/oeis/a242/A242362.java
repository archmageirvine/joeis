package irvine.oeis.a242;

import irvine.math.partition.PlanePartitionLayers;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A242362 Plane partitions into odd parts.
 * @author Gregory Morse
 */
public class A242362 extends LambdaSequence {
  /** Construct the sequence. */
  public A242362() {
    this(new PlanePartitionLayers());
  }

  private A242362(final PlanePartitionLayers counts) {
    super(0, n -> {
      Z sum = Z.ZERO;
      for (int k = (int) (n & 1); k <= n; k += 2) {
        sum = sum.add(counts.count(Math.toIntExact((n + k) / 2), k));
      }
      return sum;
    });
  }
}
