package irvine.oeis.a162;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A162859 Numbers n such that 9n^2 is a zeroless pandigital number.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A162859 extends FiniteSequence {

  /** Construct the sequence. */
  public A162859() {
    super(1, FINITE, new Z[0]);
    for (long n = 1; ; ++n) {
      final long v = 9 * n * n;
      if (v >= 1000000000) {
        break;
      }
      if (Functions.SYNDROME.i(v) == 1022) {
        add(Z.valueOf(n));
      }
    }
  }
}
