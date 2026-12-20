package irvine.oeis.a115;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A115045 Strobogrammatic time display in hours and minutes on a 24-hour four spaced digital clock. Leading zeros omitted.
 * @author Georg Fischer
 */
public class A115045 extends FiniteSequence {

  /** Construct the sequence. */
  public A115045() {
    super(1, FINITE, new Z[0]);
    for (int h = 0; h < 24; ++h) {
      for (int m = 0; m < 60; ++m) {
        final int time = 100 * h + m;
        final String display = Integer.toString(h) + m / 10 + m % 10;
        if (rotates(display)) {
          add(Z.valueOf(time));
        }
      }
    }
  }

  private static boolean rotates(final String s) {
    for (int k = 0; k < s.length(); ++k) {
      if ("012--59-86".charAt(s.charAt(k) - '0') != s.charAt(s.length() - 1 - k)) {
        return false;
      }
    }
    return true;
  }
}
