package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A060853 Number of possible games of 10-pin bowling with a total score of n.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A060853 extends FiniteSequence {

  protected enum Mode { COUNT, MIN, MAX }

  // State counts bonus balls owed: 0 open, 1 spare, 2 strike, 3 double.
  private static int bonus(final int state, final int a, final int b) {
    return (state == 0 ? 0 : a) + (state >= 2 ? b : 0) + (state == 3 ? a : 0);
  }

  private static void lastFrame(final long[][] scores, final int pins, final int strikes, final int state, final long games) {
    for (int a = 0; a <= 10; ++a) {
      for (int b = 0; b <= (a == 10 ? 10 : 10 - a); ++b) {
        final int limit = a + b < 10 ? 0 : (a == 10 && b < 10 ? 10 - b : 10);
        final int score = pins + a + b + bonus(state, a, b);
        for (int c = 0; c <= limit; ++c) {
          final int extra = (a == 10 ? 1 : 0) + (b == 10 && a == 10 ? 1 : 0) + (c == 10 && (a < 10 || b == 10) ? 1 : 0);
          scores[strikes + extra][score + c] += games;
        }
      }
    }
  }

  private static long[][] distribution() {
    // All counts fit in a long: there are 66^9 * 241 legal games.
    long[][][] counts = new long[4][10][271];
    counts[0][0][0] = 1;
    final long[][] scores = new long[13][301];
    for (int frame = 0; frame < 10; ++frame) {
      final long[][][] next = new long[4][10][271];
      for (int state = 0; state < 4; ++state) {
        for (int k = 0; k <= frame; ++k) {
          for (int s = 0; s <= 30 * frame; ++s) {
            final long games = counts[state][k][s];
            if (games != 0) {
              if (frame == 9) {
                lastFrame(scores, s, k, state, games);
              } else {
                next[state >= 2 ? 3 : 2][k + 1][s + 10 + bonus(state, 10, 0)] += games;
                for (int a = 0; a < 10; ++a) {
                  for (int b = 0; b <= 10 - a; ++b) {
                    next[a + b == 10 ? 1 : 0][k][s + a + b + bonus(state, a, b)] += games;
                  }
                }
              }
            }
          }
        }
      }
      counts = next;
    }
    return scores;
  }

  /**
   * Construct the sequence.
   * @param mode histogram or score extrema by strike count
   */
  protected A060853(final Mode mode) {
    super(0, FINITE, new Z[0]);
    final long[][] scores = distribution();
    if (mode == Mode.COUNT) {
      for (int n = 0; n <= 300; ++n) {
        long count = 0;
        for (final long[] row : scores) {
          count += row[n];
        }
        add(Z.valueOf(count));
      }
    } else {
      for (final long[] row : scores) {
        int n = mode == Mode.MIN ? 0 : 300;
        while (row[n] == 0) {
          n += mode == Mode.MIN ? 1 : -1;
        }
        add(Z.valueOf(n));
      }
    }
  }

  /** Construct the sequence. */
  public A060853() {
    this(Mode.COUNT);
  }
}
