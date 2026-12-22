package irvine.oeis.a309;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A309856 Primes of the form 2*p^3+1 where p is also prime.
 * @author Gregory Morse
 */
public class A309856 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A309856() {
    super(1, new A309857(), v -> v.pow(3).multiply(2).add(1));
  }
}
