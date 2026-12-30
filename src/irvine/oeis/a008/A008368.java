package irvine.oeis.a008;

import java.util.stream.IntStream;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence0;
import irvine.oeis.recur.RestrictedPartitionSequence;

/**
 * A008368 Number of orbits on points that are at n steps from the origin in the f.c.c. lattice.
 * @author Gregory Morse
 */
public class A008368 extends Sequence0 {

  private final Sequence mPartitions;
  private final Sequence mCorrection;
  private Z mSubtract = Z.ZERO;

  protected A008368(final int dimension) {
    final int[] parts = IntStream.rangeClosed(1, dimension).toArray();
    mPartitions = new RestrictedPartitionSequence(parts);
    parts[dimension - 1] = 2;
    mCorrection = new RestrictedPartitionSequence(parts);
  }

  /** Construct the sequence. */
  public A008368() {
    this(3);
  }

  @Override
  public Z next() {
    // Signed permutation orbits are partitions of even weight with at most d parts.
    // The distance is max(largest part, weight / 2). Subtracting successive balls
    // gives p_d(2n) - sum_{j >= 0} p_{d-1}(n - 1 - 2j).
    final Z result = mPartitions.next().subtract(mSubtract);
    mPartitions.next();
    mSubtract = mCorrection.next();
    return result;
  }
}
