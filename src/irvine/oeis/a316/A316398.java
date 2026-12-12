package irvine.oeis.a316;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316398 Number of distinct subset-averages of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A316398 extends LambdaSequence {

  /** Construct the sequence. */
  public A316398() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.AVERAGE).add(1);
    });
  }
}
