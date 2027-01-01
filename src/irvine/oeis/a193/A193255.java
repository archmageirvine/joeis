package irvine.oeis.a193;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A193255 Primes prime(k) such that the sum of the squares of digits of prime(k) equals the sum of the squares of digits of k.
 * @author Gregory Morse
 */
public class A193255 extends FilterSequence {

  /** Construct the sequence. */
  public A193255() {
    super(1, new A000040(), (k, n) -> Functions.DIGIT_SUM_SQUARES.i(n) == Functions.DIGIT_SUM_SQUARES.i(k));
  }
}
