package irvine.oeis.a227;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A227193 Difference of (product of runlengths of 1-bits) and (product of runlengths of 0-bits) in binary representation of n.
 * @author Gregory Morse
 */
public class A227193 extends PairTransformSequence {

  /** Construct the sequence. */
  public A227193() {
    super(0, new A227349(), new A227350(), (n, u, v) -> u.subtract(v));
  }
}
