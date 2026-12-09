package irvine.oeis.a279;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A279210 Length of second run of 1's in binary expansion of n.
 * @author Gregory Morse
 */
public class A279210 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A279210() {
    super(0, Z.ZERO, runs -> runs.length > 2 ? Z.valueOf(runs[2]) : Z.ZERO);
  }
}
