package irvine.oeis.a103;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

import java.time.DayOfWeek;
import java.time.format.TextStyle;
import java.util.Locale;

/**
 * A103742 Number of letters in Turkish names for days of week.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A103742 extends FiniteSequence {

  /** Construct the sequence. */
  public A103742() {
    super(1, FINITE, new Z[0]);
    final Locale turkish = Locale.forLanguageTag("tr");
    for (final DayOfWeek day : DayOfWeek.values()) {
      add(Z.valueOf(day.getDisplayName(TextStyle.FULL, turkish).length()));
    }
  }
}
