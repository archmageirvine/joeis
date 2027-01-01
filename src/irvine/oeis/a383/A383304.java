package irvine.oeis.a383;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001477;

/**
 * A383304 Nonnegative integers whose difference between the largest and smallest digits is equal to the arithmetic mean of its digits.
 * @author Gregory Morse
 */
public class A383304 extends FilterSequence {

  /** Construct the sequence. */
  public A383304() {
    super(1, new A001477(), k -> (Functions.DIGIT_MAX.l(k) - Functions.DIGIT_MIN.l(k)) * Functions.DIGIT_LENGTH.i(k) == Functions.DIGIT_SUM.i(k));
  }
}
