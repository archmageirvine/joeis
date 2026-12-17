package irvine.oeis.a175;

import irvine.oeis.a043.A043276;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A175665 a(n) is the product of the maximum run length and the minimum run length in the binary representation of n.
 * @author Gregory Morse
 */
public class A175665 extends PairTransformSequence {

  /** Construct the sequence. */
  public A175665() {
    super(1, new A043276(), new A175597(), (n, u, v) -> u.multiply(v));
  }
}
