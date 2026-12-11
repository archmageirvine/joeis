package irvine.oeis.a299;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A299701 Number of distinct subset-sums of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A299701 extends LambdaSequence {

  /** Construct the sequence. */
  public A299701() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.SUM);
    });
  }
}
