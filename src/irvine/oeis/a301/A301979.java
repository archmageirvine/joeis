package irvine.oeis.a301;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301979 Number of subset-sums minus number of subset-products of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A301979 extends LambdaSequence {

  /** Construct the sequence. */
  public A301979() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.SUM).subtract(s.count(Statistic.PRODUCT));
    });
  }
}
