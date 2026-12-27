package irvine.oeis.a380;

import irvine.oeis.LambdaSequence;
import irvine.oeis.base.DigitEdits;

/**
 * A380435 Erase digit 0 from decimal expansion of n. Then repeatedly apply the number of divisor function (A000005) onto each digit until a stationary value is reached. a(n) is the final stationary value (if it is reached for all digits).
 * @author Gregory Morse
 */
public class A380435 extends LambdaSequence {

  /** Construct the sequence. */
  public A380435() {
    super(1, n -> DigitEdits.mapDecimal(n, d -> d == 0 ? "" : d == 1 ? "1" : "2"));
  }
}
