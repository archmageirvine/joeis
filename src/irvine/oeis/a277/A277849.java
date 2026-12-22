package irvine.oeis.a277;

import irvine.oeis.a014.A014824;
import irvine.oeis.base.DigitRangeCountSequence;

/**
 * A277849 Number of digits '9' in the set of all numbers from 0 to A014824(n) = sum_{i=1..n} i*10^(n-i) = (0, 1, 12, 123, 1234, 12345, ...).
 * @author Gregory Morse
 */
public class A277849 extends DigitRangeCountSequence {

  /** Construct the sequence. */
  public A277849() {
    super(new A014824(), 10, 9);
  }
}
