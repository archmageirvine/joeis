package irvine.oeis.a381;

import irvine.oeis.a053.A053669;
import irvine.oeis.a380.A380539;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A381031 The second smallest prime not dividing n minus the smallest prime not dividing n.
 * @author Gregory Morse
 */
public class A381031 extends PairTransformSequence {

  /** Construct the sequence. */
  public A381031() {
    super(1, new A380539(), new A053669(), (n, u, v) -> u.subtract(v));
  }
}
