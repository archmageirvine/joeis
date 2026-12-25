package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A276007 a(n) = number of nonzero digits in factorial base representation of n that hit less significant nonzero digits to the right. See comments for exact definition.
 * @author Gregory Morse
 */
public class A276007 extends LambdaSequence {

  /** Construct the sequence. */
  public A276007() {
    super(0, n -> Z.valueOf(FactorialDigitArithmetic.slopes(Z.valueOf(n))[3]));
  }
}
