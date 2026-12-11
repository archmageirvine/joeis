package irvine.oeis.a091;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A091425 Write the natural numbers in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A091425 extends LambdaSequence {

  /** Construct the sequence. */
  public A091425() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 10));
  }
}
