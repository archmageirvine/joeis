package irvine.oeis.a226;

import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A226228 Numbers m such that all lengths of runs of 1's in the binary representation of m are prime numbers.
 * @author Gregory Morse
 */
public class A226228 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A226228() {
    super(runs -> BinaryRunLengthStatistic.primeLengths(runs, 1));
  }
}
