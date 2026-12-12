package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104609 Write the natural numbers in base 5 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104609 extends LambdaSequence {

  /** Construct the sequence. */
  public A104609() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 5));
  }
}
