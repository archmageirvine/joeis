package irvine.oeis.a370;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.HeinzWords;

/**
 * A370820 Number of positive integers that are a divisor of some prime index of n.
 * @author Gregory Morse
 */
public class A370820 extends HeinzWords {

  /**
   * Count distinct positive divisors of the parts.
   * @param p partition in decreasing order
   * @return size of the union of the divisor sets
   */
  public static int count(final int[] p) {
    final Set<Integer> divisors = new HashSet<>();
    int prev = 0;
    for (final int v : p) {
      if (v != prev) {
        for (int d = 1; d <= v / d; ++d) {
          if (v % d == 0) {
            divisors.add(d);
            divisors.add(v / d);
          }
        }
        prev = v;
      }
    }
    return divisors.size();
  }

  /** Construct the sequence. */
  public A370820() {
    super(p -> Z.valueOf(count(p)));
  }
}
