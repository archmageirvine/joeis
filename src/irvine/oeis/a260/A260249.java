package irvine.oeis.a260;

import java.time.Month;
import java.util.Arrays;
import java.util.Comparator;

import irvine.oeis.FiniteSequence;

/**
 * A260249 Month numbers in the Gregorian calendar, in alphabetical order of their English names.
 * @author Georg Fischer
 */
public class A260249 extends FiniteSequence {

  /** Construct the sequence. */
  public A260249() {
    super(1, FINITE, Arrays.stream(Month.values()).sorted(Comparator.comparing(Month::name)).mapToInt(Month::getValue).toArray());
  }
}
