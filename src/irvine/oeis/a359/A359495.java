package irvine.oeis.a359;

import irvine.oeis.a029.A029931;
import irvine.oeis.a230.A230877;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A359495 Sum of positions of 1's in binary expansion minus sum of positions of 1's in reversed binary expansion, where positions in a sequence are read starting with 1 from the left.
 * @author Gregory Morse
 */
public class A359495 extends PairTransformSequence {
  /** Construct the sequence. */
  public A359495() {
    super(0, new A230877(), new A029931(), (n, u, v) -> u.subtract(v));
  }
}
