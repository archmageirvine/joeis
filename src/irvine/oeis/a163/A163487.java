package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163487 Primes p such that 6*p is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A163487 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163487() {
    super(1, new FilterSequence(1, new A001043(),
      k -> k.mod(6) == 0 && k.divide(6).isProbablePrime()), k -> k.divide(6));
  }
}
