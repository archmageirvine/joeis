package irvine.oeis.a360;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a320.A320628;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A360357 Numbers k such that k and k+1 are both products of primes of nonprime index (A320628).
 * @author Gregory Morse
 */
public class A360357 extends IntersectionSequence {

  /** Construct the sequence. */
  public A360357() {
    super(1, new A320628(), new SimpleTransformSequence(new A320628(), n -> n.subtract(1)));
  }
}
