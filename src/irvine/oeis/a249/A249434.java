package irvine.oeis.a249;

import irvine.oeis.FilterLambdaSequence;
import irvine.oeis.PascalRowFactorialDivisibility;

/**
 * A249434 Integers m such that m! divides the product of elements on row m of Pascal's triangle.
 * @author Gregory Morse
 */
public class A249434 extends FilterLambdaSequence {

  /** Construct the sequence. */
  public A249434() {
    super(1, 0, n -> PascalRowFactorialDivisibility.divides(n.longValueExact()));
  }
}
