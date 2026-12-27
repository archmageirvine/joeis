package irvine.oeis.a358;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A358497 Replace each new digit in n with index 1, 2, ..., 9, 0 in order in which that digit appears in n, from left to right.
 * @author Gregory Morse
 */
public class A358497 extends LambdaSequence {

  /** Construct the sequence. */
  public A358497() {
    super(0, DigitEdits::renumber);
  }
}
