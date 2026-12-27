package irvine.oeis.a106;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A106605 Vertically symmetrical dates DDMMYYYY excluding years which are divisible by 10, considered as numbers, in increasing order.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A106605 extends FiniteSequence {

  private static int reflect(final int prefix) {
    int t = prefix;
    for (int k = prefix; k != 0; k /= 10) {
      final int d = k % 10;
      if (d == 2 || d == 5) {
        t = 10 * t + 7 - d;
      } else if (d == 0 || d == 1 || d == 8) {
        t = 10 * t + d;
      } else {
        return -1;
      }
    }
    return t;
  }

  protected A106605(final boolean monthFirst, final boolean condensed) {
    super(1, FINITE, new Z[0]);
    final int scale = condensed ? 100 : 10000;
    final int limit = condensed ? 1000 : 10000;
    for (int k = limit / 10; k < limit; ++k) {
      final int date = reflect(k);
      if (date > 0) {
        final int first = date / scale / 100;
        final int second = date / scale % 100;
        final int month = monthFirst ? first : second;
        final int day = monthFirst ? second : first;
        // The largest day possible with these digits is 28.
        if (month >= 1 && month <= 12 && day >= 1 && day <= 28) {
          add(Z.valueOf(date));
        }
      }
    }
  }

  /** Construct the sequence. */
  public A106605() {
    this(false, false);
  }
}
