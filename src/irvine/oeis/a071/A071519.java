package irvine.oeis.a071;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A071519 Numbers whose square is a zeroless pandigital number (i.e., use the digits 1 through 9 once).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A071519 extends FiniteSequence {

  /** Construct the sequence. */
  public A071519() {
    super(1, FINITE, new Z[0]);
    for (long n = 1; ; ++n) {
      final long v = n * n;
      if (v >= 1000000000) {
        break;
      }
      if (Functions.SYNDROME.i(v) == 1022) {
        add(Z.valueOf(n));
      }
    }
  }
}
