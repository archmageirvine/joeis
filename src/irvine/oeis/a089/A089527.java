package irvine.oeis.a089;

import irvine.oeis.a000.A000040;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A089527 p(k) such that 2*p(k)+3 and 2*p(k+1) + 3 are consecutive primes, where p(i) denotes the i-th prime.
 * @author Gregory Morse
 */
public class A089527 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A089527() {
    super(1, new A089526(), new A000040()::a);
  }
}
