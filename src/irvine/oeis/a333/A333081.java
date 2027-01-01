package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.oeis.prime.PrimeFilterSequence;

/**
 * A333081 Primes p such that p+q+1 is prime, where q is the digit-reversal of p.
 * @author Gregory Morse
 */
public class A333081 extends PrimeFilterSequence {

  /** Construct the sequence. */
  public A333081() {
    super(1, p -> p.add(Functions.REVERSE.z(p)).add(1).isProbablePrime());
  }
}
