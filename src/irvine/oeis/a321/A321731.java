package irvine.oeis.a321;

import java.util.Arrays;

import irvine.math.partition.PartitionDiagramCounts;
import irvine.math.partition.PrimeIndexProfiles;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A321731 Number of ways to partition the Young diagram of the integer partition with Heinz number n into vertical sections of the same sizes as the parts of the original partition.
 * @author Gregory Morse
 */
public class A321731 extends LambdaSequence {
  /** Construct the sequence. */
  public A321731() {
    super(1, n -> vertical(n, true));
  }

  private static Z vertical(final long n, final boolean matching) {
    final int[] shape = Arrays.stream(PrimeIndexProfiles.parts(Z.valueOf(n))).mapToInt(Z::intValueExact).toArray();
    return matching ? PartitionDiagramCounts.vertical(shape, shape) : PartitionDiagramCounts.vertical(shape);
  }
}
