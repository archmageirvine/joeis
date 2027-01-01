package irvine.oeis.a284;

import irvine.math.z.Z;
import irvine.oeis.base.BinaryRunLengthStatistic;

/**
 * A284559 a(n) = LCM of run lengths in binary representation of n.
 * @author Gregory Morse
 */
public class A284559 extends BinaryRunLengthStatistic {

  /** Construct the sequence. */
  public A284559() {
    super(0, Z.ONE, runs -> {
      Z lcm = Z.ONE;
      for (final int r : runs) {
        lcm = lcm.lcm(Z.valueOf(r));
      }
      return lcm;
    });
  }
}
