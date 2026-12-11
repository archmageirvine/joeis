package irvine.oeis.a327;

import irvine.math.partition.PrimeIndexDivisors.Rule;
import irvine.oeis.PrimeIndexFilter;

/**
 * A327685 Nonprime numbers whose prime indices have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A327685 extends PrimeIndexFilter {

  /** Construct the sequence. */
  public A327685() {
    super(1, p -> p.length() > 1 && Rule.COMMON_DIVISOR.accepts(p));
  }
}
