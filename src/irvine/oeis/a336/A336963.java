package irvine.oeis.a336;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A336963 Left-rotate run-lengths of consecutive equal digits in binary representation of n.
 * @author Gregory Morse
 */
public class A336963 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A336963() {
    super(0, Z.ZERO, runs -> {
      Z t = Z.ZERO;
      for (int j = 0; j < runs.length; ++j) {
        final int k = runs[(j + 1) % runs.length];
        t = (j & 1) == 0 ? t.add(1).shiftLeft(k).subtract(1) : t.shiftLeft(k);
      }
      return t;
    });
  }
}
