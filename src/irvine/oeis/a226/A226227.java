package irvine.oeis.a226;

import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A226227 Numbers m such that all lengths of runs of 0's in the binary representation of m are prime numbers.
 * @author Gregory Morse
 */
public class A226227 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A226227() {
    super(runs -> BinaryRunLengthStatistic.primeLengths(runs, 0));
  }
}
