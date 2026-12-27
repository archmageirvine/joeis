package irvine.oeis.a340;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A340917 Integers m that have at least one divisor d such that reverse(d+m/d) is a substring of m.
 * @author Gregory Morse
 */
public class A340917 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A340917() {
    super(1, 1, n -> DecimalDivisorFunctions.containsPairSum(n, true));
  }
}
