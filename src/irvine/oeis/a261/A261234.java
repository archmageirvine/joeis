package irvine.oeis.a261;

import irvine.math.MemoryFunctionInt3;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;
import irvine.util.Pair;

/**
 * A261234 a(n) = number of steps to reach (3^n)-1 when starting from k = (3^(n+1))-1 and repeatedly applying the map that replaces k with k - (sum of digits in base-3 representation of k).
 * @author Gregory Morse
 */
public class A261234 extends Sequence0 {

  private final boolean mFirst;
  private int mN = -1;

  // Start distance d below the top boundary of a block of 3^n numbers.
  // Return the step count and the distance below its bottom boundary.
  private final MemoryFunctionInt3<Pair<Z, Integer>> mJump = new MemoryFunctionInt3<>() {
    @Override
    protected Pair<Z, Integer> compute(final int n, final int prefixSum, final int d) {
      if (n == 0) {
        return d == 1 ? new Pair<>(Z.ONE, prefixSum) : new Pair<>(Z.ZERO, d - 1);
      }
      Z count = Z.ZERO;
      int distance = d;
      for (int digit = 2; digit >= 0; --digit) {
        final Pair<Z, Integer> jump = get(n - 1, prefixSum + digit, distance);
        count = count.add(jump.left());
        distance = jump.right();
      }
      return new Pair<>(count, distance);
    }
  };

  A261234(final boolean first) {
    mFirst = first;
  }

  /** Construct the sequence. */
  public A261234() {
    this(false);
  }

  @Override
  public Z next() {
    final Pair<Z, Integer> first = mJump.get(++mN, 2, 1);
    // With leading digit 1 the final subtraction crosses the boundary by exactly one.
    return mFirst ? first.left() : first.left().add(mJump.get(mN, 1, first.right()).left());
  }
}
