package irvine.oeis.a273;

import irvine.math.function.Functions;
import irvine.oeis.FilterNumberSequence;

/**
 * A273188 Numbers whose digit sum is divisible by 8.
 * @author Gregory Morse
 */
public class A273188 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A273188() {
    super(1, 0, n -> Functions.DIGIT_SUM.l(10, n) % 8 == 0);
  }
}
