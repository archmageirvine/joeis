package irvine.oeis.a060;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.time.temporal.ChronoUnit;

/**
 * A060512 Number of units of time making up the next larger unit: seconds, minutes, hours, days, weeks, years, centuries, millennia.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A060512 extends FiniteSequence {

  /**
   * Construct the sequence.
   * @param weeks include weeks
   */
  protected A060512(final boolean weeks) {
    super(1, FINITE, new Z[0]);
    long previous = 1;
    for (final ChronoUnit unit : new ChronoUnit[] {ChronoUnit.MINUTES, ChronoUnit.HOURS, ChronoUnit.DAYS, ChronoUnit.WEEKS, ChronoUnit.YEARS, ChronoUnit.CENTURIES, ChronoUnit.MILLENNIA}) {
      if (weeks || unit != ChronoUnit.WEEKS) {
        final long seconds = unit.getDuration().getSeconds();
        add(Z.valueOf(seconds / previous));
        previous = seconds;
      }
    }
  }

  /** Construct the sequence. */
  public A060512() {
    this(true);
  }
}
