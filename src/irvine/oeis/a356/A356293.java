package irvine.oeis.a356;

import irvine.oeis.a000.A000217;
import irvine.oeis.a225.A225809;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A356293 Primes p such that if q is the next prime, (p+q)/6 is a triangular number.
 * @author Gregory Morse
 */
public class A356293 extends A225809 {

  /** Construct the sequence. */
  public A356293() {
    super(new SimpleTransformSequence(1, new A000217(), v -> v.multiply(6)));
  }
}
