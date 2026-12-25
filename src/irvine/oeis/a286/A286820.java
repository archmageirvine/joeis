package irvine.oeis.a286;

import irvine.oeis.LambdaSequence;
import irvine.oeis.transform.FactorialDigitArithmetic;

/**
 * A286820 a(n) = smallest positive multiple of n whose factorial base representation contains only 0's and 1's.
 * @author Gregory Morse
 */
public class A286820 extends LambdaSequence {

  /** Construct the sequence. */
  public A286820() {
    super(1, n -> FactorialDigitArithmetic.binaryMultiple(Math.toIntExact(n)));
  }
}
