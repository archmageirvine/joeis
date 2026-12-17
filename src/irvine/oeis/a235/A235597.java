package irvine.oeis.a235;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A235597 Squares in which each digit exceeds the previous digit by more than one.
 * @author Georg Fischer, Gregory Morse
 */
public class A235597 extends FiniteSequence {

  private static boolean isIncreasing(int n) {
    while (n >= 10) {
      final int d = n % 10;
      n /= 10;
      if (d - n % 10 < 2) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A235597() {
    super(1, FINITE, new Z[0]);
    // A gap of at least two allows at most five digits.
    for (int n = 0; n * n < 100000; ++n) {
      if (isIncreasing(n * n)) {
        add(Z.valueOf(n * n));
      }
    }
  }
}
