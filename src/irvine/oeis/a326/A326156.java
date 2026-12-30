package irvine.oeis.a326;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A326156 Number of nonempty subsets of {1..n} whose product is divisible by their sum.
 * @author Gregory Morse
 */
public class A326156 extends Sequence0 {

  private final int mFirst;
  private int mN = -1;

  protected A326156(final int first) {
    mFirst = first;
  }

  /** Construct the sequence. */
  public A326156() {
    this(1);
  }

  // For a fixed target sum, ways[d] counts subsets by sum whose
  // product still needs a factor d. Evaluate the polynomials at
  // 2^(n+1), since every coefficient is bounded by 2^n.
  private Z count(final int target) {
    final int width = mN + 1;
    final Z[] ways = new Z[target + 1];
    ways[target] = Z.ONE;
    for (int k = mFirst; k <= Math.min(target, mN); ++k) {
      // The new divisor never exceeds d, so ascending order uses k once.
      for (int d = 1; d <= target; ++d) {
        if (ways[d] != null) {
          final int r = d / Functions.GCD.i(d, k);
          final Z t = ways[d].shiftLeft(k * width);
          ways[r] = ways[r] == null ? t : ways[r].add(t);
        }
      }
    }
    return ways[1] == null ? Z.ZERO : ways[1].shiftRight(width * target).and(Z.ONE.shiftLeft(width).subtract(1));
  }

  @Override
  public Z next() {
    final Z factorial = Functions.FACTORIAL.z(++mN);
    Z sum = Z.ZERO;
    for (int s = 1; s <= mN * (mN + 1) / 2; ++s) {
      if (factorial.mod(s) == 0) {
        sum = sum.add(count(s));
      }
    }
    return sum;
  }
}
