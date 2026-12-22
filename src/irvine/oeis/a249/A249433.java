package irvine.oeis.a249;

import irvine.oeis.FilterLambdaSequence;
import irvine.oeis.PascalRowFactorialDivisibility;

/**
 * A249433 Integers k such that k! does not divide the product of elements on row k of Pascal's triangle.
 * @author Gregory Morse
 */
public class A249433 extends FilterLambdaSequence {

  /** Construct the sequence. */
  public A249433() {
    super(1, 0, n -> !PascalRowFactorialDivisibility.divides(n.longValueExact()));
  }
}
