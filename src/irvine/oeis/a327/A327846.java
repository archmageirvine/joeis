package irvine.oeis.a327;

import java.time.Month;
import java.util.Arrays;
import java.util.stream.IntStream;

import irvine.oeis.FiniteSequence;

/**
 * A327846 Full days remaining in the month on the Gregorian calendar starting at n-th day of a non-leap year.
 * @author Georg Fischer
 */
public class A327846 extends FiniteSequence {

  /** Construct the sequence. */
  public A327846() {
    super(1, FINITE, Arrays.stream(Month.values()).flatMapToInt(m -> IntStream.range(0, m.length(false)).map(k -> m.length(false) - k - 1)).toArray());
  }
}
