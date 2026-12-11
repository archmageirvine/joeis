package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104614 Write the natural numbers in base 11 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104614 extends LambdaSequence {

  /** Construct the sequence. */
  public A104614() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 11));
  }
}
