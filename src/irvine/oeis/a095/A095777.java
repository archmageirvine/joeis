package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A095777 Number of successive bases starting at 2 in which n uses only decimal digits, or 0 if all bases work.
 * @author Gregory Morse
 */
public class A095777 extends LambdaSequence {

  /** Construct the sequence. */
  public A095777() {
    super(1, n -> Z.valueOf(initialBases(n)));
  }

  static long initialBases(final long n) {
    if (n < 10) {
      return 0;
    }
    for (long b = 11; ; ++b) {
      for (long m = n; m > 0; m /= b) {
        if (m % b >= 10) {
          return b - 2;
        }
      }
    }
  }
}
