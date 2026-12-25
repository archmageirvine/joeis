package irvine.oeis.a167;

import irvine.oeis.a227.A227349;
import irvine.oeis.a227.A227350;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A167489 Product of run lengths in binary representation of n.
 * @author Gregory Morse
 */
public class A167489 extends PairTransformSequence {
  /** Construct the sequence. */
  public A167489() {
    super(0, new A227349(), new A227350(), (n, u, v) -> u.multiply(v));
  }
}
