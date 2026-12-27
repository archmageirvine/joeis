package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a034.A034961;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163488 Primes p such that 5*p is a sum of 3 consecutive primes.
 * @author Gregory Morse
 */
public class A163488 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163488() {
    super(1, new FilterSequence(1, new A034961(),
      k -> k.mod(5) == 0 && k.divide(5).isProbablePrime()), k -> k.divide(5));
  }
}
