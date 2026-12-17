package irvine.oeis.games;

import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * Five-card poker hands, classified by the best hand obtainable using the wild cards.
 * @author Gregory Morse
 */
public class PokerHands extends FiniteSequence {

  /** Deck and wild card rules. */
  protected enum Deck {
    /** Standard deck. */
    STANDARD,
    /** One additional joker. */
    JOKER,
    /** Two additional jokers. */
    JOKERS,
    /** All four twos are wild. */
    DEUCES
  }

  /** Reporting orders used for wild-card hands. */
  protected enum Ranking {
    /** Full house outranks four of a kind, and two pair outranks three of a kind. */
    FULL_HOUSE_FIRST,
    /** Standard best hands, listed with flush before four of a kind. */
    FLUSH_FIRST,
    /** Standard best hands, listed with flush before full house. */
    FLUSH_BEFORE_FULL_HOUSE
  }

  private static final int ROYAL = 31 << 8;
  private static final int WHEEL = (1 << 12) | 15;

  private static boolean straight(final int mask) {
    if ((mask & ~WHEEL) == 0) {
      return true;
    }
    for (int run = 31; run <= ROYAL; run <<= 1) {
      if ((mask & ~run) == 0) {
        return true;
      }
    }
    return false;
  }

  private static void classify(final long[] counts, final boolean alternate, final int wild, final int mask, final int max, final long ways) {
    final int distinct = Integer.bitCount(mask);
    if (distinct == 1) {
      counts[10] += ways;
    } else if (alternate && distinct == 2 && max <= 3) {
      final long flush = wild == 3 && straight(mask) ? 4 : 0;
      counts[8] += flush;
      counts[6] += ways - flush;
    } else if (max + wild == 4) {
      // With three wild cards a suited pair of ranks can instead make a straight flush.
      final long flush = wild == 3 && straight(mask) ? 4 : 0;
      counts[(mask & ~ROYAL) == 0 ? 9 : 8] += flush;
      counts[7] += ways - flush;
    } else if (distinct == 2) {
      counts[6] += ways;
    } else if (distinct == 5 - wild) {
      // Exactly four suit assignments are flushes for each choice of wild cards.
      final long flush = 4;
      if (straight(mask)) {
        counts[(mask & ~ROYAL) == 0 ? 9 : 8] += flush;
        counts[4] += ways - flush;
      } else {
        counts[5] += flush;
        counts[wild == 2 && !alternate ? 3 : wild] += ways - flush;
      }
    } else {
      counts[alternate && max <= 2 ? 5 - distinct : max + wild == 3 ? 3 : 5 - distinct] += ways;
    }
  }

  private static void search(final long[] counts, final boolean alternate, final int wild, final int rank, final int left, final int mask, final int max, final long ways) {
    if (left == 0) {
      classify(counts, alternate, wild, mask, max, ways);
      return;
    }
    for (int r = rank; r < 13; ++r) {
      long suits = 1;
      for (int k = 1; k <= Math.min(left, 4); ++k) {
        suits = suits * (5 - k) / k;
        search(counts, alternate, wild, r + 1, left - k, mask | (1 << r), Math.max(max, k), ways * suits);
      }
    }
  }

  private static long[] tally(final Deck deck, final boolean alternate) {
    final long[] counts = new long[11];
    final int jokers = deck == Deck.DEUCES ? 4 : deck == Deck.JOKERS ? 2 : deck == Deck.JOKER ? 1 : 0;
    long decks = 1;
    for (int wild = 0; wild <= jokers; ++wild) {
      final long[] row = new long[counts.length];
      search(row, alternate, wild, deck == Deck.DEUCES ? 1 : 0, 5 - wild, 0, 0, 1);
      for (int k = 0; k < row.length; ++k) {
        counts[k] += decks * row[k];
      }
      decks = decks * (jokers - wild) / (wild + 1);
    }
    return counts;
  }

  private static long[] hands(final Deck deck, final boolean royal, final boolean ascending, final boolean highCard) {
    final long[] counts = tally(deck, false);
    int size = deck == Deck.STANDARD ? 10 : 11;
    if (!royal) {
      counts[8] += counts[9];
      counts[9] = counts[10];
      --size;
    }
    final long[] res = Arrays.copyOfRange(counts, highCard ? 0 : 1, size);
    if (!ascending) {
      for (int k = 0, j = res.length - 1; k < j; ++k, --j) {
        final long t = res[k];
        res[k] = res[j];
        res[j] = t;
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param deck wild card rule
   * @param royal separate royal flushes
   * @param ascending report weakest hands first
   * @param highCard include hands with no pair
   */
  protected PokerHands(final int offset, final Deck deck, final boolean royal, final boolean ascending, final boolean highCard) {
    super(offset, FINITE, hands(deck, royal, ascending, highCard));
  }

  private static long[] hands(final Deck deck, final Ranking order) {
    final long[] c = tally(deck, order == Ranking.FULL_HOUSE_FIRST);
    final long straightFlush = c[8] + c[9];
    switch (order) {
      case FULL_HOUSE_FIRST:
        return new long[] {c[10], straightFlush, c[6], c[5], c[7], c[4], c[2], c[3], c[1]};
      case FLUSH_FIRST:
        return new long[] {c[10], straightFlush, c[5], c[7], c[6], c[4], c[3], c[2], c[1]};
      default:
        return new long[] {c[10], straightFlush, c[7], c[5], c[6], c[4], c[3], c[2], c[1]};
    }
  }

  /**
   * Construct the sequence.
   * @param offset first index
   * @param deck wild card rule
   * @param order ranking and reporting order
   */
  protected PokerHands(final int offset, final Deck deck, final Ranking order) {
    super(offset, FINITE, hands(deck, order));
  }
}
