package irvine.oeis.a163;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A163381 a(n) = the (decimal equivalent of the) smallest integer that can be made by rotating the binary digits of n any number of positions to the left or right. a(n) in binary may contain fewer digits, after leading 0's are removed, than n written in binary has.
 * @author Gregory Morse
 */
public class A163381 extends LambdaSequence {

  /** Construct the sequence. */
  public A163381() {
    super(1, DigitEdits::minRotation);
  }
}
