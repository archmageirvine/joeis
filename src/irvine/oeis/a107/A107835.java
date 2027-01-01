package irvine.oeis.a107;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A107835 Slowest increasing sequence where a(n)-(first digit of a(n)) is prime.
 * @author Gregory Morse
 */
public class A107835 extends FilterSequence {

  /** Construct the sequence. */
  public A107835() {
    super(1, new A000027(), k -> k.subtract(Functions.LEADING_DIGIT.i(k)).isProbablePrime());
  }
}
