package irvine.oeis.a238;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A238448 Smallest number m such that 2^m contains a string of n consecutive increasing digits in its decimal representation.
 * @author Georg Fischer, Gregory Morse
 */
public class A238448 extends FiniteSequence {

  private static final int BASE = 1000000000;

  private static int run(final long pair, final int step, final boolean leading) {
    long v = pair;
    int previous = 11;
    int length = 0;
    int best = 0;
    for (int k = 0; k < 18 && (!leading || v != 0); ++k) {
      final int d = (int) (v % 10);
      length = previous - d == step ? length + 1 : 1;
      best = Math.max(best, length);
      previous = d;
      v /= 10;
    }
    return best;
  }

  // The ten-digit searches take several seconds each. Pass zero for
  // the cached exponent to recompute the final term as well.
  A238448(final int base, final int step, final int cached) {
    super(1, FINITE, new Z[0]);
    final boolean[] filter = new boolean[10000];
    for (int d = 0; d < 7; ++d) {
      final int digits = 1111 * d + (step > 0 ? 123 : 3210);
      filter[digits] = true;
    }
    int[] power = new int[16];
    power[0] = 1;
    int used = 1;
    final int limit = cached == 0 ? 10 : 9;
    for (int exponent = 0; size() < limit; ++exponent) {
      // Keep nine digits per limb. Any run of at most ten digits lies
      // in a pair of adjacent limbs, and a run of eight or more has at
      // least four consecutive digits on one side of that boundary.
      int best = 1;
      for (int i = 0; i < used; ++i) {
        final int high = i + 1 < used ? power[i + 1] : 0;
        if (i == 0 || size() < 7 || filter[high % 10000] || filter[power[i] / 100000]) {
          best = Math.max(best, run((long) high * BASE + power[i], step, i + 2 >= used));
        }
      }
      while (size() < Math.min(best, limit)) {
        add(Z.valueOf(exponent));
      }
      int carry = 0;
      for (int i = 0; i < used; ++i) {
        final long v = (long) power[i] * base + carry;
        carry = (int) (v / BASE);
        power[i] = (int) (v % BASE);
      }
      if (carry != 0) {
        if (used == power.length) {
          power = Arrays.copyOf(power, 2 * used);
        }
        power[used++] = carry;
      }
    }
    if (cached != 0) {
      add(Z.valueOf(cached));
    }
  }

  /** Construct the sequence. */
  public A238448() {
    this(2, 1, 244178);
  }
}
