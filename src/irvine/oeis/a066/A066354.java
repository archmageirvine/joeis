package irvine.oeis.a066;

import java.util.Arrays;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;
import irvine.util.Combination;

/**
 * A066354 Number of hands that peg n points in the "show" phase of 6-card cribbage.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A066354 extends FiniteSequence {

  protected A066354(final int minFlush) {
    super(0, FINITE, new int[0]);
    final int[] counts = new int[30];
    final int[] suits = new int[4];
    final int[] ranks = new int[14];
    final int[] sums = new int[32];
    final Combination comb = new Combination(52, 5);
    int[] cards;
    while ((cards = comb.next()) != null) {
      Arrays.fill(ranks, 0);
      Arrays.fill(suits, 0);
      int score = 0;
      int jacks = 0;
      int flush = 0;
      int subsets = 1;
      for (final int card : cards) {
        final int rank = card / 4;
        final int suit = card % 4;
        flush = Math.max(flush, ++suits[suit]);
        if (rank == 10) {
          jacks |= 1 << suit;
        }
        score += 2 * ranks[rank]++;
        // Every subset totaling fifteen scores two.
        for (int k = 0; k < subsets; ++k) {
          if ((sums[subsets + k] = sums[k] + Math.min(rank + 1, 10)) == 15) {
            score += 2;
          }
        }
        subsets *= 2;
      }
      // Only maximal runs score, with one choice of card per rank.
      int run = 0;
      int ways = 1;
      for (final int r : ranks) {
        if (r == 0) {
          if (run >= 3) {
            score += run * ways;
          }
          run = 0;
          ways = 1;
        } else {
          ++run;
          ways *= r;
        }
      }
      // Distinguish each starter in turn for flush and nobs.
      for (final int card : cards) {
        final int suit = card % 4;
        final int nobs = card / 4 != 10 && (jacks & (1 << suit)) != 0 ? 1 : 0;
        final int points = flush >= minFlush && (flush == 5 || suits[suit] == 1) ? flush : 0;
        ++counts[score + points + nobs];
      }
    }
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }

  /** Construct the sequence. */
  public A066354() {
    this(4);
  }
}
