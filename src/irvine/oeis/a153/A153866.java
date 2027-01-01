package irvine.oeis.a153;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A153866 Largest of four consecutive Fibonacci numbers whose sum is a prime number.
 * @author Gregory Morse
 */
public class A153866 extends FilterSequence {

  /** Construct the sequence. */
  public A153866() {
    super(1, new A000045().skip(3), 3, (k, v) -> Functions.FIBONACCI.z(k + 2).subtract(Functions.FIBONACCI.z(k - 2)).isProbablePrime());
  }
}
