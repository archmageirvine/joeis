package irvine.oeis.a104;

import irvine.oeis.a000.A000290;
import irvine.oeis.a051.A051034;
import irvine.oeis.transform.DirectTransformSequence;

/**
 * A104230 Minimal number of primes needed to sum to n^2.
 * @author Gregory Morse
 */
public class A104230 extends DirectTransformSequence {
  /** Construct the sequence. */
  public A104230() {
    super(2, new A051034(), new A000290());
  }
}
