package irvine.oeis.a183;

import irvine.oeis.transform.DecimalDivisorFunctions;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A183107 Sum of palindromic divisors of numbers k such that the sum of the palindromic divisors of k is palindromic.
 * @author Gregory Morse
 */
public class A183107 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A183107() {
    super(1, new A183106(), n -> DecimalDivisorFunctions.palindromicSum(n.longValueExact()));
  }
}
