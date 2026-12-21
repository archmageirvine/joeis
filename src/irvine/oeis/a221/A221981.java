package irvine.oeis.a221;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A221981 Primes q = 4*p+1, where p == 2 (mod 5) is also prime.
 * @author Gregory Morse
 */
public class A221981 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A221981() {
    super(1, new A221982(), v -> v.multiply(4).add(1));
  }
}
