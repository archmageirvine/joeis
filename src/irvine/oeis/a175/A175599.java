package irvine.oeis.a175;

import irvine.oeis.a043.A043276;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A175599 The difference between maximal run length and minimal run length in binary representation of n.
 * @author Gregory Morse
 */
public class A175599 extends PairTransformSequence {

  /** Construct the sequence. */
  public A175599() {
    super(1, new A043276(), new A175597(), (n, u, v) -> u.subtract(v));
  }
}
