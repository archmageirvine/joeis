package irvine.oeis.a074;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A074446 Number of 4-ary Lyndon words of length n over GF(4) with trace 0 and subtrace 0.
 * @author Gregory Morse
 */
public class A074446 extends Sequence1 {

  // Symbols 0, 1, x, x+1 with x^2 = x+1.
  private static final int[][] PRODUCT = {{0, 0, 0, 0}, {0, 1, 2, 3}, {0, 2, 3, 1}, {0, 3, 1, 2}};
  private final List<Z[]> mWords = new ArrayList<>();
  private final int mTrace;
  private final int mSubtrace;

  A074446(final int trace, final int subtrace) {
    mTrace = trace;
    mSubtrace = subtrace;
    final Z[] empty = new Z[16];
    Arrays.fill(empty, Z.ZERO);
    empty[0] = Z.ONE;
    mWords.add(empty);
  }

  /** Construct the sequence. */
  public A074446() {
    this(0, 0);
  }

  private void step() {
    final Z[] prev = mWords.get(mWords.size() - 1);
    final Z[] next = new Z[16];
    Arrays.fill(next, Z.ZERO);
    for (int t = 0; t < 4; ++t) {
      for (int s = 0; s < 4; ++s) {
        for (int x = 0; x < 4; ++x) {
          final int k = 4 * (t ^ x) + (s ^ PRODUCT[t][x]);
          next[k] = next[k].add(prev[4 * t + s]);
        }
      }
    }
    mWords.add(next);
  }

  @Override
  public Z next() {
    final int n = mWords.size();
    step();
    Z sum = Z.ZERO;
    // A block repeated d times has trace d*t and subtrace d*s + C(d,2)*t^2.
    for (final Z dd : Jaguar.factor(n).divisors()) {
      final int d = dd.intValueExact();
      final int mu = Functions.MOBIUS.i(d);
      if (mu != 0) {
        final Z[] counts = mWords.get(n / d);
        for (int t = 0; t < 4; ++t) {
          if (((d & 1) == 0 ? 0 : t) == mTrace) {
            for (int s = 0; s < 4; ++s) {
              final int u = ((d & 1) == 0 ? 0 : s) ^ ((d & 2) == 0 ? 0 : PRODUCT[t][t]);
              if (u == mSubtrace) {
                sum = sum.signedAdd(mu > 0, counts[4 * t + s]);
              }
            }
          }
        }
      }
    }
    return sum.divide(n);
  }
}
