package irvine.oeis.a325;

import irvine.math.partition.PrimeIndexSubsets;
import irvine.math.partition.PrimeIndexSubsets.Statistic;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A325802 Numbers with one more divisor than distinct subset-sums of their prime indices.
 * @author Gregory Morse
 */
public class A325802 extends FilterSequence {

  /** Construct the sequence. */
  public A325802() {
    super(1, new A000027(), n -> {
      final PrimeIndexSubsets s = new PrimeIndexSubsets(n);
      return s.submultisets().subtract(s.count(Statistic.SUM)).isOne();
    });
  }
}
