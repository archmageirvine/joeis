package irvine.oeis.a155;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A155833 Primes in which smallest digit is final digit.
 * @author Gregory Morse
 */
public class A155833 extends FilterSequence {

  /** Construct the sequence. */
  public A155833() {
    super(1, new A000040(), k -> Functions.DIGIT_MIN.i(k) == k.mod(10));
  }
}
