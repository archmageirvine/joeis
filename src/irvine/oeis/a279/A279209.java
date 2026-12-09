package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A279209 Length of first run of 0's in binary expansion of n.
 * @author Gregory Morse
 */
public class A279209 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A279209() {
    super(0, Z.ONE, runs -> runs.length > 1 ? Z.valueOf(runs[1]) : Z.ZERO);
  }
}
