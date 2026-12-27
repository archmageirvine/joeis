package irvine.oeis.a289;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A289270 Primes p such that 10*p is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A289270 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A289270() {
    super(1, new FilterSequence(1, new A001043(),
      k -> k.mod(10) == 0 && k.divide(10).isProbablePrime()), k -> k.divide(10));
  }
}
