package irvine.oeis.a132;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A132660 Numbers which, together with their squares in base ten, contain all digits from 1 to 9 exactly twice.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A132660 extends FiniteSequence {

  private static boolean check(final int[] count, long n) {
    while (n > 0) {
      final int d = (int) (n % 10);
      if (d == 0 || ++count[d] > 2) {
        return false;
      }
      n /= 10;
    }
    return true;
  }

  /** Construct the sequence. */
  public A132660() {
    super(1, FINITE, new Z[0]);
    // The total length 18 requires six digits in n, twelve in n^2.
    for (long n = 316228; n < 1000000; ++n) {
      final int[] count = new int[10];
      if (check(count, n) && check(count, n * n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
