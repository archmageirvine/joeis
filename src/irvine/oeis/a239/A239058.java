package irvine.oeis.a239;

import irvine.oeis.FilterNumberSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A239058 Numbers whose divisors all appear as a substring in their decimal expansion.
 * @author Gregory Morse
 */
public class A239058 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A239058() {
    super(1, 1, n -> DecimalDivisorFunctions.containsAll(n));
  }
}
