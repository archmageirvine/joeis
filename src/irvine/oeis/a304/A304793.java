package irvine.oeis.a304;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A304793 Number of distinct positive subset-sums of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A304793 extends LambdaSequence {

  /** Construct the sequence. */
  public A304793() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.SUM).subtract(1);
    });
  }
}
