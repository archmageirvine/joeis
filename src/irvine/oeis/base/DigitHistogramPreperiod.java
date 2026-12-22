package irvine.oeis.base;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.a001.A001477;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * Number of histogram iterations before the first state on the eventual cycle.
 * @author Gregory Morse
 */
public class DigitHistogramPreperiod extends SimpleTransformSequence {

  /**
   * Start each iteration with the digits of the index.
   * @param base digit base
   */
  protected DigitHistogramPreperiod(final int base) {
    this(new A001477(), base);
  }

  /**
   * Start each iteration with the digits of the underlying term.
   * @param source sequence supplying the initial integers
   * @param base digit base
   */
  protected DigitHistogramPreperiod(final Sequence source, final int base) {
    super(0, source, v -> preperiod(v, base));
  }

  private static int[] histogram(final int[] v) {
    int max = 0;
    for (final int digit : v) {
      max = Math.max(max, digit);
    }
    final int[] counts = new int[max + 1];
    for (final int digit : v) {
      ++counts[digit];
    }
    return counts;
  }

  private static Z preperiod(final Z n, final int base) {
    final int[] seed = n.toString(base).chars().map(c -> Character.digit(c, base)).toArray();
    int[] slow = histogram(seed);
    int[] fast = histogram(slow);
    // Locate the cycle and then count the steps from the seed to its entrance.
    while (!Arrays.equals(slow, fast)) {
      slow = histogram(slow);
      fast = histogram(histogram(fast));
    }
    slow = seed;
    long length = 0;
    while (!Arrays.equals(slow, fast)) {
      slow = histogram(slow);
      fast = histogram(fast);
      ++length;
    }
    return Z.valueOf(length);
  }
}
