package irvine.oeis.a349;

import irvine.oeis.IntersectionSequence;
import irvine.oeis.a001.A001358;
import irvine.oeis.a348.A348897;

/**
 * A349202 Numbers k of the form (x + y)*(x^2 + y^2) such that (x + y) and (x^2 + y^2) are primes.
 * @author Gregory Morse
 */
public class A349202 extends IntersectionSequence {

  /** Construct the sequence. */
  public A349202() {
    super(1, new A001358(), new A348897());
  }
}
