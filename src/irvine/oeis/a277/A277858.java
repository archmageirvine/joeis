package irvine.oeis.a277;

import irvine.oeis.base.DigitDifferenceSequence;

/**
 * A277858 The absolute difference between a(n) and a(n+1) is visible in a(n).
 * @author Gregory Morse
 */
public class A277858 extends DigitDifferenceSequence {

  /** Construct the sequence. */
  public A277858() {
    super(Mode.SUBSTRING);
  }
}
