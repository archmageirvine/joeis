package irvine.oeis.a053;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.time.temporal.ChronoUnit;

/**
 * A053401 Number of seconds in the time units: second, minute, hour, day, week, month, year, century, millennium, (a)eon.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A053401 extends FiniteSequence {

  /** Construct the sequence. */
  public A053401() {
    super(1, FINITE, new Z[0]);
    for (final ChronoUnit unit : new ChronoUnit[] {ChronoUnit.SECONDS, ChronoUnit.MINUTES, ChronoUnit.HOURS, ChronoUnit.DAYS, ChronoUnit.WEEKS, ChronoUnit.MONTHS, ChronoUnit.YEARS, ChronoUnit.CENTURIES, ChronoUnit.MILLENNIA, ChronoUnit.ERAS}) {
      add(Z.valueOf(unit.getDuration().getSeconds()));
    }
  }
}
