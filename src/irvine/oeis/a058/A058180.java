package irvine.oeis.a058;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.string.English;

/**
 * A058180 Numbers whose English names include all five vowels exactly once.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A058180 extends FiniteSequence {

  private void test(final int n) {
    int mask = 0;
    for (final char c : English.SINGLETON.toText(n).toCharArray()) {
      final int i = "aeiou".indexOf(c);
      if (i >= 0) {
        if ((mask & (1 << i)) != 0) {
          return;
        }
        mask |= 1 << i;
      }
    }
    if (mask == 31) {
      add(Z.valueOf(n));
    }
  }

  /** Construct the sequence. */
  public A058180() {
    super(1, FINITE, new Z[0]);
    // "hundred" and "thousand" each use u. Larger scale names repeat i.
    // After "thousand", "and" would repeat a, so only multiples of 1000 remain.
    for (int k = 1; k < 1000; ++k) {
      test(k);
    }
    for (int k = 1; k < 100; ++k) {
      test(1000 * k);
    }
  }
}
