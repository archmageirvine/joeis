package irvine.oeis.a033;

import java.time.Month;
import java.util.Arrays;

import irvine.oeis.FiniteSequence;

/**
 * A033986 Order of first letter of n-th month of the year.
 * @author Georg Fischer
 */
public class A033986 extends FiniteSequence {

  /** Construct the sequence. */
  public A033986() {
    super(1, FINITE, Arrays.stream(Month.values()).mapToInt(m -> m.name().charAt(0) - 'A' + 1).toArray());
  }
}
