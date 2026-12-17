package irvine.oeis.a073;

import java.time.Month;
import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A073305 Remaining days in leap year at end of n-th month.
 * @author Georg Fischer
 */
public class A073305 extends FiniteSequence {

  /** Construct the sequence. */
  public A073305() {
    super(0, FINITE, IntStream.rangeClosed(0, 12).map(m -> m == 12 ? 0 : 367 - Month.of(m + 1).firstDayOfYear(true)).toArray());
  }
}
