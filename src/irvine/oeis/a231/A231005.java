package irvine.oeis.a231;

import java.time.Month;
import java.time.Year;
import java.util.function.Predicate;

import irvine.oeis.FilterNumberSequence;

/**
 * A231005 Number of months after which a date can fall on the same day of the week, in the Gregorian calendar.
 * @author Gregory Morse
 */
public class A231005 extends FilterNumberSequence {

  protected enum Match {
    NONE, WEEKDAY, FULL
  }

  private static Predicate<Long> gaps(final boolean years, final boolean julian, final Predicate<Match> accept) {
    // The calendar repeats after 28 Julian or 400 Gregorian years.
    final int period = years ? 400 : 12 * (julian ? 28 : 400);
    final int[] weekday = new int[period];
    final int[] length = new int[period];
    int day = 0;
    for (int k = 0; k < period; ++k) {
      final int year = years ? k : k / 12;
      weekday[k] = day % 7;
      // Matching January 1 suffices for the existence of a matching date:
      // the March-to-December weekday shift also occurs the following January.
      length[k] = years ? Year.of(year).length() : Month.of(1 + k % 12).length(julian ? year % 4 == 0 : Year.isLeap(year));
      day += length[k];
    }
    return gap -> {
      final int shift = (int) (gap % period);
      Match best = Match.NONE;
      for (int k = 0; k < period; ++k) {
        final int j = (k + shift) % period;
        if (weekday[k] == weekday[j]) {
          if (length[k] == length[j]) {
            return accept.test(Match.FULL);
          }
          best = Match.WEEKDAY;
        }
      }
      return accept.test(best);
    };
  }

  /**
   * Construct a sequence of month differences.
   * @param offset sequence offset
   * @param julian use the Julian rather than the Gregorian calendar
   * @param accept required match between the starting and ending months
   */
  protected A231005(final int offset, final boolean julian, final Predicate<Match> accept) {
    this(offset, false, julian, accept);
  }

  /**
   * Construct a sequence of Gregorian year or calendar month differences.
   * @param offset sequence offset
   * @param years use whole Gregorian years
   * @param julian use Julian months
   * @param accept required match
   */
  protected A231005(final int offset, final boolean years, final boolean julian, final Predicate<Match> accept) {
    super(offset, 0, gaps(years, julian, accept));
  }

  /** Construct the sequence. */
  public A231005() {
    this(0, false, m -> m != Match.NONE);
  }
}
