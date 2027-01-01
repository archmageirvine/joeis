package irvine.oeis.a163;

import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163855 Primes p such that p+6 is a Fibonacci number.
 * @author Gregory Morse
 */
public class A163855 extends FilterSequence {

  /** Construct the sequence. */
  public A163855() {
    super(1, new SimpleTransformSequence(0, new A000045(), n -> n.subtract(6)), n -> n.signum() > 0 && n.isProbablePrime());
  }
}
