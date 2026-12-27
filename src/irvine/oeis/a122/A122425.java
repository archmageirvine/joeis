package irvine.oeis.a122;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.DecimalDivisorFunctions;

/**
 * A122425 a(n) = lexicographically greatest divisor of n in decimal representation.
 * @author Gregory Morse
 */
public class A122425 extends LambdaSequence {

  /** Construct the sequence. */
  public A122425() {
    super(1, n -> DecimalDivisorFunctions.greatestWord(n));
  }
}
