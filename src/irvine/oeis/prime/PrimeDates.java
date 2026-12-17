package irvine.oeis.prime;

import java.time.Month;
import java.util.ArrayList;

import irvine.factor.prime.Fast;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * Prime concatenations of calendar dates, in chronological order.
 * @author Gregory Morse
 */
public class PrimeDates extends FiniteSequence {

  private static ArrayList<Z> dates(final boolean leap, final boolean dayFirst, final boolean padded, final boolean pure) {
    final Fast prime = new Fast();
    final ArrayList<Z> res = new ArrayList<>();
    for (final Month month : Month.values()) {
      final int m = month.getValue();
      for (int d = 1; d <= month.length(leap); ++d) {
        final int first = dayFirst ? d : m;
        final int last = dayFirst ? m : d;
        final int date = first * (padded || last >= 10 ? 100 : 10) + last;
        if (prime.isPrime(date) && (!pure || (prime.isPrime(m) && prime.isPrime(d)))) {
          res.add(Z.valueOf(date));
        }
      }
    }
    return res;
  }

  /**
   * Construct the sequence.
   * @param leap use a leap year
   * @param dayFirst put the day before the month
   * @param padded use two digits for the second field
   * @param pure require prime day and month
   */
  protected PrimeDates(final boolean leap, final boolean dayFirst, final boolean padded, final boolean pure) {
    super(1, FINITE, dates(leap, dayFirst, padded, pure));
  }
}
