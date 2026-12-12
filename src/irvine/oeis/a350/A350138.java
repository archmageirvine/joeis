package irvine.oeis.a350;

import irvine.oeis.a000.A000670;
import irvine.oeis.a349.A349058;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A350138 Number of non-weakly alternating patterns of length n.
 * @author Gregory Morse
 */
public class A350138 extends PairTransformSequence {

  /** Construct the sequence. */
  public A350138() {
    super(0, new A000670(), new A349058(), (n, u, v) -> u.subtract(v));
  }
}
