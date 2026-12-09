package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A144790 Consider the runs of 1's in the binary representation of n, each of these runs being on the edge of the binary representation n and/or being bounded by 0's. a(n) = the length of the shortest such run of 1's in binary n.
 * @author Gregory Morse
 */
public class A144790 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A144790() {
    super(1, Z.ZERO, runs -> Z.valueOf(shortest(runs, 1)));
  }
}
