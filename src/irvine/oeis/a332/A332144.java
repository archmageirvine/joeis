package irvine.oeis.a332;

import java.util.Comparator;

import irvine.math.function.Functions;
import irvine.oeis.base.DigitLengthOrder;

/**
 * A332144 Nonnegative numbers ordered by number of digits, and then by sum of digits, and then by value.
 * @author Gregory Morse
 */
public class A332144 extends DigitLengthOrder {

  /** Construct the sequence. */
  public A332144() {
    super(10, Comparator.comparingInt(n -> Functions.DIGIT_SUM.i(10, n)));
  }
}
