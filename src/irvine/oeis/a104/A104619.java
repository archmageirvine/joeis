package irvine.oeis.a104;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.NaturalNumberDigitDiagonal;

/**
 * A104619 Write the natural numbers in base 16 in a triangle with k digits in the k-th row, as shown below. Sequence gives the leading diagonal.
 * @author Gregory Morse
 */
public class A104619 extends LambdaSequence {

  /** Construct the sequence. */
  public A104619() {
    super(1, n -> NaturalNumberDigitDiagonal.digit(n, 16));
  }
}
