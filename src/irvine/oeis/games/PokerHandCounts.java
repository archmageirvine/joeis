package irvine.oeis.games;

import java.util.Arrays;

/**
 * Counts of poker hands from a standard deck, with aces high or low.
 * @author Gregory Morse
 */
public final class PokerHandCounts {

  private PokerHandCounts() { }

  /**
   * Test for consecutive ranks, with bit zero representing a deuce.
   * @param ranks set of ranks
   * @param length length of the run
   * @return whether the run occurs
   */
  public static boolean straight(final int ranks, final int length) {
    final int mask = (ranks << 1) | (ranks >> 12);
    int runs = mask;
    for (int k = 1; k < length; ++k) {
      runs &= mask >> k;
    }
    return runs != 0;
  }

  private static final int[] SUITS = {1, 4, 6, 4, 1};
  private static final int[] OTHER_SUITS = {1, 3, 3, 1, 0};

  private static void count(final long[] counts, final int length, final int[] freq, final int ranks, final int ways) {
    int pairs = 0;
    int triples = 0;
    for (final int f : freq) {
      if (f == 4) {
        counts[2] += ways;
        return;
      }
      if (f >= 2) {
        ++pairs;
      }
      if (f == 3) {
        ++triples;
      }
    }
    if (triples > 0 && pairs > 1) {
      counts[3] += ways;
      return;
    }
    // With at most seven cards only one suit can make a flush.
    int rest = ways;
    if (Integer.bitCount(ranks) >= length) {
      for (int suit = ranks; suit != 0; suit = (suit - 1) & ranks) {
        if (Integer.bitCount(suit) >= length) {
          int weight = 4;
          for (int r = 0; r < freq.length; ++r) {
            weight *= OTHER_SUITS[freq[r] - ((suit >> r) & 1)];
          }
          final int category = length == 5 && (suit >> 8) == 31 ? 0 : straight(suit, length) ? 1 : 4;
          counts[category] += weight;
          rest -= weight;
        }
      }
    }
    final int category = straight(ranks, length) ? 5 : triples > 0 ? 6 : pairs > 1 ? 7 : pairs == 1 ? 8 : 9;
    counts[category] += rest;
  }

  private static void enumerate(final long[] counts, final int length, final int[] freq, final int ranks, final int ways, final int rank, final int left) {
    if (left == 0) {
      count(counts, length, freq, ranks, ways);
    } else if (rank < freq.length) {
      for (int f = 0; f <= Math.min(left, 4); ++f) {
        freq[rank] = f;
        enumerate(counts, length, freq, f == 0 ? ranks : ranks | (1 << rank), ways * SUITS[f], rank + 1, left - f);
      }
      freq[rank] = 0;
    }
  }

  /**
   * Count hands by best category, from royal flush down to high card.
   * @param cards number of cards
   * @param splitRoyal whether to distinguish royal flushes
   * @return counts from strongest to weakest
   */
  public static long[] counts(final int cards, final boolean splitRoyal) {
    if (cards != 3 && (cards < 5 || cards > 7)) {
      throw new IllegalArgumentException();
    }
    final long[] counts = new long[10];
    enumerate(counts, Math.min(5, cards), new int[13], 0, 1, 0, cards);
    if (splitRoyal) {
      return counts;
    }
    counts[1] += counts[0];
    return Arrays.copyOfRange(counts, 1, counts.length);
  }
}
