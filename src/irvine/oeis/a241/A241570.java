package irvine.oeis.a241;

import irvine.oeis.a007.A007908;
import irvine.oeis.prime.PrimeSubsequence;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A241570 Primes of the form: (concatenation of first n positive integers) - 1.
 * @author Georg Fischer
 */
public class A241570 extends PrimeSubsequence {

  /** Construct the sequence. */
  public A241570() {
    super(new SimpleTransformSequence(new A007908(), k -> k.subtract(1)));
  }
}
