package irvine.oeis.a101;

import java.time.LocalDate;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A101944 Number of months in a 400-year cycle that have the thirteenth day of the month fall on the n-th day of the week, beginning with Sunday.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A101944 extends FiniteSequence {

  /** Construct the sequence. */
  public A101944() {
    super(1, FINITE, new Z[0]);
    final int[] counts = new int[7];
    for (int year = 1; year <= 400; ++year) {
      for (int month = 1; month <= 12; ++month) {
        ++counts[LocalDate.of(year, month, 13).getDayOfWeek().getValue() % 7];
      }
    }
    for (final int count : counts) {
      add(Z.valueOf(count));
    }
  }
}
