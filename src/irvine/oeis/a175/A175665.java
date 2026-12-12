package irvine.oeis.a175;

import irvine.oeis.a043.A043276;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A175665 The product of maximal run and minimal run lengths in the binary representation of n.
 * @author Gregory Morse
 */
public class A175665 extends PairTransformSequence {

  /** Construct the sequence. */
  public A175665() {
    super(1, new A043276(), new A175597(), (n, u, v) -> u.multiply(v));
  }
}
