package irvine.oeis.a325;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A325799 Sum of the prime indices of n minus the number of distinct positive subset-sums of the prime indices of n.
 * @author Gregory Morse
 */
public class A325799 extends LambdaSequence {

  /** Construct the sequence. */
  public A325799() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.weight().subtract(s.count(Statistic.SUM).subtract(1));
    });
  }
}
