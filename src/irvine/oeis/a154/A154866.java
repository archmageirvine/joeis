package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154866 Primes p such that smallest digit of p is odd and smallest digit of prime(p) is also odd.
 * @author Gregory Morse
 */
public class A154866 extends FilterSequence {

  /** Construct the sequence. */
  public A154866() {
    super(1, new A000040(), n ->
      Functions.DIGIT_MIN.z(10, n).isOdd() && Functions.DIGIT_MIN.z(10, Functions.PRIME.z(n)).isOdd());
  }
}
