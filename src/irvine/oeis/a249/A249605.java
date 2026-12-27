package irvine.oeis.a249;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A249605 Dissectible numbers in the sense of Gunjikar and Kaprekar.
 * @author Georg Fischer, Gregory Morse
 */
public class A249605 extends FiniteSequence {

  /** Construct the sequence. */
  public A249605() {
    super(1, FINITE, new Z[0]);
    // Both sides are quadratic in 10^k for k repeated digits, so k=0,1,2 suffice.
    for (int n = 1; n <= 999; ++n) {
      final int a = n / 100;
      final int b = n / 10 % 10;
      final int c = n % 10;
      final int x = 121 * n / 1000 % 10;
      final int y = 121 * n / 10 % 10;
      if (121 * n == 10000 * a + 1000 * x + 100 * b + 10 * y + c
        && 12321 * n == 1000000 * a + 110000 * x + 1000 * b + 110 * y + c) {
        add(Z.valueOf(n));
      }
    }
  }
}
