package irvine.oeis.a347;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A347040 Times on a 12-hour digital clock with 6 digits at which the three continuously moving hands of an analog clock, in the best approximation, enclose the same angles with one another, i.e., have the smallest sum of squares of the deviations from 120 degrees. When interpreting the terms as times of the day in the form hh:mm:ss, padding to the left with zeros is assumed.
 * @author Georg Fischer, Gregory Morse
 */
public class A347040 extends FiniteSequence {

  /** Construct the sequence. */
  public A347040() {
    super(1, FINITE, new Z[0]);
    // In thirds of a revolution per 12 hours the relative speeds are 2157, 2124 and 33.
    final int scale = 2157 * 2157 + 2124 * 2124 + 33 * 33;
    for (int k = 1; k <= 35; ++k) {
      if (k % 3 != 0) {
        // At the minute-hour target k, choose the closest second-hour target j congruent to -k mod 3.
        final int j = 3 * ((k * (2157 + 33) + 49) / 99) - k;
        final int dot = 2157 * j + 2124 * (j - k) + 33 * k;
        final int t = (int) ((43200L * dot + scale / 2) / scale);
        add(Z.valueOf(10000 * (t / 3600) + 100 * (t / 60 % 60) + t % 60));
      }
    }
  }
}
