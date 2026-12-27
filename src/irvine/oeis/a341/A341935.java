package irvine.oeis.a341;

import java.util.HashSet;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A341935 a(0) = 0; for n &gt; 0, a(n) is the smallest positive integer not yet in the sequence that can be created by adding 1 or -1, for digits &gt; 0, to every digit in a(n-1).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A341935 extends FiniteSequence {

  /** Construct the sequence. */
  public A341935() {
    super(0, FINITE, new int[0]);
    final Set<Integer> seen = new HashSet<>();
    int n = 0;
    while (n != Integer.MAX_VALUE) {
      seen.add(n);
      add(Z.valueOf(n));
      n = least(Integer.toString(n), 0, 0, seen);
    }
  }

  private static int least(final String digits, final int k, final int value, final Set<Integer> seen) {
    if (k == digits.length()) {
      return seen.contains(value) ? Integer.MAX_VALUE : value;
    }
    final int d = digits.charAt(k) - '0';
    final int up = least(digits, k + 1, value * (d == 9 ? 100 : 10) + d + 1, seen);
    return d == 0 ? up : Math.min(up, least(digits, k + 1, value * 10 + d - 1, seen));
  }
}
