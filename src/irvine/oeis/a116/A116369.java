package irvine.oeis.a116;

import java.time.LocalDate;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A116369 Day of the week corresponding to Jan 01 of a given year (n=0 for the year 2000).
 * @author Gregory Morse
 */
public class A116369 extends LambdaSequence {

  /** Construct the sequence. */
  public A116369() {
    super(0, n -> Z.valueOf(LocalDate.of(2000 + (int) (n % 400), 1, 1).getDayOfWeek().getValue() % 7 + 1));
  }
}
