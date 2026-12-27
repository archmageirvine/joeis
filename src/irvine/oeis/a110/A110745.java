package irvine.oeis.a110;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A110745 a(n) is a number such that if odd positioned digits are deleted one gets n and if even positioned digits are deleted one gets n reversed. Counting is from the LSB side. The position of LSB is one.
 * @author Gregory Morse
 */
public class A110745 extends LambdaSequence {

  /** Construct the sequence. */
  public A110745() {
    super(1, DigitEdits::interleaveReverse);
  }
}
