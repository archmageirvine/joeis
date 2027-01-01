package irvine.oeis.a154;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A154316 Primes prime(k) such that abs(sum of digits of prime(k) - sum of digits of k) &lt; 2.
 * @author Gregory Morse
 */
public class A154316 extends FilterSequence {

  /** Construct the sequence. */
  public A154316() {
    super(1, new A000040(), (k, n) -> Math.abs(Functions.DIGIT_SUM.i(n) - Functions.DIGIT_SUM.i(k)) < 2);
  }
}
