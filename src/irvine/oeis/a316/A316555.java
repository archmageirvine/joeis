package irvine.oeis.a316;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A316555 Number of distinct GCDs of nonempty submultisets of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A316555 extends LambdaSequence {

  /** Construct the sequence. */
  public A316555() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.GCD);
    });
  }
}
