package irvine.oeis.a169;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A169819 a(n) = total number of distinct divisors of n and all of its substrings.
 * @author Gregory Morse
 */
public class A169819 extends LambdaSequence {

  /** Construct the sequence. */
  public A169819() {
    super(1, n -> DecimalDivisorFunctions.substringDivisors(n));
  }
}
