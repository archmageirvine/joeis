package irvine.oeis.a340;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A340916 Integers m that have at least one divisor d such that d+m/d is a substring of m.
 * @author Gregory Morse
 */
public class A340916 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A340916() {
    super(1, 1, n -> DecimalDivisorFunctions.containsPairSum(n, false));
  }
}
