package irvine.math.group;

import java.util.HashSet;
import java.util.Set;

import irvine.math.function.Functions;

/**
 * Class numbers of real quadratic orders by reduction.
 * @author Gregory Morse
 */
public final class RealQuadraticClassNumber {

  private RealQuadraticClassNumber() { }

  // Each ordinary ideal class gives one cycle of reduced quadratic
  // irrationals (sqrt(d) + b)/(2a) under the continued fraction map.
  private static int cycle(final Set<Integer> seen, final int d, final int r, int a, int b, final boolean narrow) {
    int length = 0;
    while (seen.add(b * r + a)) {
      ++length;
      b = (r + b) / (2 * a) * (2 * a) - b;
      a = (d - b * b) / (4 * a);
    }
    // A step reverses orientation, so even periods give two narrow classes.
    return length == 0 ? 0 : narrow && (length & 1) == 0 ? 2 : 1;
  }

  /**
   * Count classes of primitive forms for a positive nonsquare discriminant.
   * @param d discriminant
   * @param narrow true for the narrow class number
   * @return class number
   */
  public static int count(final int d, final boolean narrow) {
    final int r = Functions.SQRT.i(d);
    if ((d & 2) != 0 || r * r == d) {
      throw new IllegalArgumentException();
    }
    final Set<Integer> seen = new HashSet<>();
    int count = 0;
    for (int b = r - ((r ^ d) & 1); b > 0; b -= 2) {
      // d = b^2 + 4ac, |2a - sqrt(d)| < b; test a and c together.
      final int ac = (d - b * b) / 4;
      for (int a = (r - b) / 2 + 1; a * a <= ac; ++a) {
        if (ac % a == 0 && Functions.GCD.i(Functions.GCD.i(a, b), ac / a) == 1) {
          count += cycle(seen, d, r, a, b, narrow);
          count += cycle(seen, d, r, ac / a, b, narrow);
        }
      }
    }
    return count;
  }
}
