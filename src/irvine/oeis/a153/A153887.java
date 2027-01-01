package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A153887 Smallest of five consecutive Fibonacci numbers whose sum is a prime number.
 * @author Gregory Morse
 */
public class A153887 extends FilterSequence {

  /** Construct the sequence. */
  public A153887() {
    super(1, new A000045().skip(0), 0, (k, v) -> Functions.FIBONACCI.z(k + 6).subtract(Functions.FIBONACCI.z(k + 1)).isProbablePrime());
  }
}
