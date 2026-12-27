package irvine.oeis.a164;

import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001043;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A164132 Primes which are an eighth of the sum of two consecutive primes.
 * @author Gregory Morse
 */
public class A164132 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A164132() {
    super(1, new FilterSequence(1, new A001043(),
      k -> k.mod(8) == 0 && k.divide(8).isProbablePrime()), k -> k.divide(8));
  }
}
