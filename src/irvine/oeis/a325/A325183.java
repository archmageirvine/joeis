package irvine.oeis.a325;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FerrersStatistics;
import irvine.oeis.LambdaSequence;

/**
 * A325183 Heinz number of the origin-to-boundary partition of the Young diagram of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A325183 extends LambdaSequence {

  private static Z heinz(final long n) {
    final int[] counts = FerrersStatistics.distanceCounts(FerrersStatistics.fromHeinz(n));
    Z result = Z.ONE;
    for (int j = 1; j < counts.length && counts[j] != 0; ++j) {
      result = result.multiply(Functions.PRIME.z(counts[j]));
    }
    return result;
  }

  /** Construct the sequence. */
  public A325183() {
    super(1, A325183::heinz);
  }
}
