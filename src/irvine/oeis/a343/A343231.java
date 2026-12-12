package irvine.oeis.a343;

import irvine.oeis.transform.PairTransformSequence;

/**
 * A343231 A binary encoding of the nonzero digits in balanced ternary representation of n.
 * @author Gregory Morse
 */
public class A343231 extends PairTransformSequence {

  /** Construct the sequence. */
  public A343231() {
    super(0, new A343228(), new A343229(), (n, u, v) -> u.add(v));
  }
}
