package irvine.oeis.a301;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A301957 Number of distinct subset-products of the integer partition with Heinz number n.
 * @author Gregory Morse
 */
public class A301957 extends LambdaSequence {

  /** Construct the sequence. */
  public A301957() {
    super(1, n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(Z.valueOf(n));
      return s.count(Statistic.PRODUCT);
    });
  }
}
