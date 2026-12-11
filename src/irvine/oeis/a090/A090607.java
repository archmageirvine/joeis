package irvine.oeis.a090;

import irvine.oeis.a089.A089144;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A090607 Primes of the form 6*p - 5 such that p and 6*p - 1 are primes.
 * @author Gregory Morse
 */
public class A090607 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A090607() {
    super(1, new A089144(), k -> k.multiply(6).subtract(5));
  }
}
