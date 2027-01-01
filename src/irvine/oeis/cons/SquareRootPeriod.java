package irvine.oeis.cons;

import java.util.stream.LongStream;

import irvine.math.predicate.Predicates;
import irvine.math.z.PellConvergents;

/**
 * Periodic part of the simple continued fraction of a square root.
 * @author Gregory Morse
 */
public final class SquareRootPeriod {

  private SquareRootPeriod() { }

  /**
   * Return one period, including the final twice-integer-part term.
   * @param n nonnegative radicand
   * @return the period, empty for squares
   */
  public static LongStream terms(final long n) {
    if (Predicates.SQUARE.is(n)) {
      return LongStream.empty();
    }
    final PellConvergents cf = new PellConvergents(n);
    final long end = 2 * cf.step();
    return LongStream.concat(LongStream.generate(cf::step).takeWhile(a -> a != end), LongStream.of(end));
  }

  /**
   * Count occurrences without storing the period.
   * @param n positive radicand
   * @param digit partial quotient to count
   * @return number of occurrences, or -1 for squares
   */
  public static long count(final long n, final long digit) {
    if (Predicates.SQUARE.is(n)) {
      return -1;
    }
    final PellConvergents cf = new PellConvergents(n);
    final long end = 2 * cf.step();
    long count = 0;
    long a;
    do {
      a = cf.step();
      if (a == digit) {
        ++count;
      }
    } while (a != end);
    return count;
  }
}
