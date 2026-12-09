package irvine.oeis.a144;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A144789 Consider the runs of 0's in the binary representation of n, each of these runs being on the edge of the binary representation n and/or being bounded by 1's. a(n) = the length of the shortest such run (with positive length) of 0's in binary n. a(n) = 0 if there are no runs of 0's in binary n.
 * @author Gregory Morse
 */
public class A144789 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A144789() {
    super(1, Z.ZERO, runs -> Z.valueOf(shortest(runs, 0)));
  }
}
