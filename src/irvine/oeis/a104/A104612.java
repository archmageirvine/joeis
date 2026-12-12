package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104612 Write the natural numbers in base 8 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104612 extends LambdaSequence {

  /** Construct the sequence. */
  public A104612() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 8));
  }
}
