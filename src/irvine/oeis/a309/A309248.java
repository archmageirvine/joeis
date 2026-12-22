package irvine.oeis.a309;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A309248 Primes p such that p * (sum of digits of p) - 2 is prime.
 * @author Gregory Morse
 */
public class A309248 extends FilterSequence {

  /** Construct the sequence. */
  public A309248() {
    super(1, new A000040(), n -> n.multiply(Functions.DIGIT_SUM.z(10, n)).subtract(2).isProbablePrime());
  }
}
