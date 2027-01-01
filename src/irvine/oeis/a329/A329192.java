package irvine.oeis.a329;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A329192 Fibonacci numbers with arithmetic mean of digits an integer (sum of digits = a multiple of number of digits).
 * @author Gregory Morse
 */
public class A329192 extends FilterSequence {

  /** Construct the sequence. */
  public A329192() {
    super(1, new A000045(), (k, n) -> k > 1 && Functions.DIGIT_SUM.l(n) % Functions.DIGIT_LENGTH.l(n) == 0);
  }
}
