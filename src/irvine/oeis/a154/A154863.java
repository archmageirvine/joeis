package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154863 Primes p such that largest digit of prime(p) is even.
 * @author Gregory Morse
 */
public class A154863 extends FilterSequence {

  /** Construct the sequence. */
  public A154863() {
    super(1, new A000040(), n -> Functions.DIGIT_MAX.z(10, Functions.PRIME.z(n)).isEven());
  }
}
