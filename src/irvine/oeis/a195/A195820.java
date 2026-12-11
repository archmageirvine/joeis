package irvine.oeis.a195;

import irvine.oeis.a000.A000070;
import irvine.oeis.a092.A092269;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A195820 Total number of smallest parts in all partitions of n that do not contain 1 as a part.
 * @author Gregory Morse
 */
public class A195820 extends PairTransformSequence {

  /** Construct the sequence. */
  public A195820() {
    super(1, new A000070(), new A092269(), (n, u, v) -> v.subtract(u));
  }
}
