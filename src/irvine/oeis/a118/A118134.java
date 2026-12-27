package irvine.oeis.a118;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A118134 Primes p such that 4p is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A118134 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A118134() {
    super(1, new FilterSequence(1, new A001043(),
      k -> k.mod(4) == 0 && k.divide(4).isProbablePrime()), k -> k.divide(4));
  }
}
