package irvine.oeis.a003;

import java.time.LocalDate;
import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A003786 Day-of-month at weekly intervals from Jan 01 of a leap year (a finite sequence with 53 terms).
 * @author Georg Fischer
 */
public class A003786 extends FiniteSequence {

  /** Construct the sequence, */
  public A003786() {
    super(1, FINITE, IntStream.rangeClosed(0, 52).map(k -> LocalDate.ofYearDay(2000, 7 * k + 1).getDayOfMonth()).toArray());
  }
}
