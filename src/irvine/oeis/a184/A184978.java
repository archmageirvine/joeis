package irvine.oeis.a184;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A184978 The months of the Gregorian calendar of less than 31 days.
 * @author Georg Fischer
 */
public class A184978 extends FiniteSequence {

  /** Construct the sequence. */
  public A184978() {
    super(1, FINITE, Arrays.stream(Month.values()).filter(m -> m.maxLength() < 31).mapToInt(Month::getValue).toArray());
  }
}
