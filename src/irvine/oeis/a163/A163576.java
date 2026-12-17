package irvine.oeis.a163;

import java.util.TreeSet;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A163576 Near-factorions: equal to the sum of the factorials of all but one of their digits in base 10.
 * @author Georg Fischer, Gregory Morse
 */
public class A163576 extends FiniteSequence {

  /**
   * All possible positive sums of at most seven digit factorials.
   * For eight or more digits even the maximum sum is too small.
   * @return possible sums in increasing order
   */
  public static TreeSet<Integer> factorialSums() {
    final TreeSet<Integer> sums = new TreeSet<>();
    collect(sums, 7, 0, 0);
    return sums;
  }

  private static void collect(final TreeSet<Integer> sums, final int left, final int start, final int sum) {
    for (int d = start; d < 10; ++d) {
      final int next = sum + Functions.FACTORIAL.i(d);
      sums.add(next);
      if (left > 1) {
        collect(sums, left - 1, d, next);
      }
    }
  }

  private static boolean matches(final int n, final int remaining, final int omitted, final boolean near) {
    if (remaining < 0 || (near && omitted > 1)) {
      return false;
    }
    if (n == 0) {
      return remaining == 0 && (!near || omitted == 1);
    }
    return matches(n / 10, remaining - Functions.FACTORIAL.i(n % 10), omitted, near)
      || matches(n / 10, remaining, omitted + 1, near);
  }

  protected A163576(final boolean near) {
    super(1, FINITE, new Z[0]);
    for (final int n : factorialSums()) {
      if (matches(n, n, 0, near)) {
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A163576() {
    this(true);
  }
}
