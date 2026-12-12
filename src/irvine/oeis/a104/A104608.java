package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104608 Write the natural numbers in base 4 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104608 extends LambdaSequence {

  /** Construct the sequence. */
  public A104608() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 4));
  }
}
