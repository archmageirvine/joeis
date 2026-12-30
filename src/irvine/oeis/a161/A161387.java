package irvine.oeis.a161;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A161387 Primes p such that (p-1)/2 is an (odd) binary palindrome.
 * @author Gregory Morse
 */
public class A161387 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A161387() {
    super(1, new A161388(), t -> t.multiply2().add(1));
  }
}
