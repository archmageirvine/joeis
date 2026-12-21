package irvine.oeis.a384;

import irvine.math.z.Z;
import irvine.oeis.PartitionSupportSequence;

/**
 * A384392 Number of integer partitions of n whose distinct parts are maximally refined.
 * @author Gregory Morse
 */
public class A384392 extends PartitionSupportSequence {

  /** Construct the sequence. */
  public A384392() {
    super(0);
  }

  private void search(final int[] parts, final int size, final int weight, final int start, final Z sums) {
    addSupport(parts, size, weight);
    Z forbidden = sums;
    for (int j = start; j + weight < parts.length; ++j) {
      // A chosen part cannot be a subset sum of smaller omitted parts.
      if (!forbidden.testBit(j)) {
        parts[size] = j;
        search(parts, size + 1, weight + j, j + 1, forbidden);
      }
      forbidden = forbidden.or(forbidden.shiftLeft(j));
    }
  }

  @Override
  protected void enumerate(final int limit) {
    search(new int[limit + 1], 0, 0, 1, Z.ONE);
  }
}
