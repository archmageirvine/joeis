package irvine.oeis.a316;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316557 Number of distinct integer averages of subsets of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A316557 extends LambdaSequence {

  /** Construct the sequence. */
  public A316557() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.INTEGER_AVERAGE);
    });
  }
}
