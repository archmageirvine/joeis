package irvine.oeis.a144;

import irvine.oeis.base.BinaryRunLengthFilter;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A144793 Consider the runs of 0's in the binary representation of n, each of these runs being on the edge of the binary representation n and/or being bounded by 1's. Consider also the runs of 1's in the binary representation of n, each of these runs being on the edge of the binary representation n and/or being bounded by 0's. A positive integer n is included in this sequence if the length of the shortest such run of 0's in binary n equals the length of the shortest such run of 1's in binary n.
 * @author Gregory Morse
 */
public class A144793 extends BinaryRunLengthFilter {

  /** Construct the sequence. */
  public A144793() {
    super(runs -> BinaryRunLengthStatistic.shortest(runs, 0) == BinaryRunLengthStatistic.shortest(runs, 1));
  }
}
