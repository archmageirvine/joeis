package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104607 Write the natural numbers in base 3 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104607 extends LambdaSequence {

  /** Construct the sequence. */
  public A104607() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 3));
  }
}
