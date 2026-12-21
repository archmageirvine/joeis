package irvine.oeis.a277;

import irvine.oeis.a014.A014824;
import irvine.oeis.base.DigitRangeCountSequence;

/**
 * A277836 Number of '6' digits in the set of all numbers from 0 to A014824(n) = Sum_{i=1..n} i*10^(n-i) = (0, 1, 12, 123, 1234, 12345, ...).
 * @author Gregory Morse
 */
public class A277836 extends DigitRangeCountSequence {

  /** Construct the sequence. */
  public A277836() {
    super(new A014824(), 10, 6);
  }
}
