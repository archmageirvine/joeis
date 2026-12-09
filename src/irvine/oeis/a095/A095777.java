package irvine.oeis.a095;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A095777 Number of terms generated for n in increasing bases starting at 2 until the last term with only decimal digits is reached, or 0 where the number of such terms would be infinite (n&lt;10).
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
