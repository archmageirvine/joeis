package irvine.oeis.a330;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitSetRows;

/**
 * A330286 Tally the digits of n: list the distinct digits of n in order of appearance, each followed by the respective count, concatenate.
 * @author Gregory Morse
 */
public class A330286 extends LambdaSequence {

  /** Construct the sequence. */
  public A330286() {
    super(0, DigitSetRows::tally);
  }
}
