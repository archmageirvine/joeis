package irvine.oeis.a174;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.oeis.base.DigitEdits;

/**
 * A174210 In the sequence of nonnegative natural numbers delete every 2nd, 4th, 6th, 8th... occurrence of each individual digit 0, 1, 2,.., 9.
 * @author Gregory Morse
 */
public class A174210 extends Sequence0 {

  private final boolean[] mOdd = new boolean[10];
  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      final StringBuilder kept = new StringBuilder();
      for (final char c : Long.toString(++mN).toCharArray()) {
        final int k = c - '0';
        mOdd[k] = !mOdd[k];
        if (mOdd[k]) {
          kept.append(c);
        }
      }
      if (kept.length() > 0) {
        return DigitEdits.number(kept);
      }
    }
  }
}
