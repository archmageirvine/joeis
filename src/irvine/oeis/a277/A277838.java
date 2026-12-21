package irvine.oeis.a277;

import irvine.oeis.a014.A014824;
import irvine.oeis.base.DigitRangeCountSequence;

/**
 * A277838 Number of '8' digits in the set of all numbers from 0 to A014824(n) = Sum_{i=1..n} i*10^(n-i) = (0, 1, 12, 123, 1234, 12345, ...).
 * @author Gregory Morse
 */
public class A277838 extends DigitRangeCountSequence {

  /** Construct the sequence. */
  public A277838() {
    super(new A014824(), 10, 8);
  }
}
