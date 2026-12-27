package irvine.oeis.a164;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A164134 Primes p such that 12*p is the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A164134 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A164134() {
    super(1, new FilterSequence(1, new A001043(),
      k -> k.mod(12) == 0 && k.divide(12).isProbablePrime()), k -> k.divide(12));
  }
}
