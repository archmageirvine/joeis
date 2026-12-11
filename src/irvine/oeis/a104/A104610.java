package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104610 Write the natural numbers in base 6 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104610 extends LambdaSequence {

  /** Construct the sequence. */
  public A104610() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 6));
  }
}
