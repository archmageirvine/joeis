package irvine.oeis.a365;

import irvine.oeis.a000.A000041;
import irvine.oeis.a364.A364915;
import irvine.oeis.transform.PairTransformSequence;

/**
 * A365068 Number of integer partitions of n with some part that can be written as a nonnegative linear combination of the other distinct parts.
 * @author Gregory Morse
 */
public class A365068 extends PairTransformSequence {

  /** Construct the sequence. */
  public A365068() {
    super(0, new A000041(), new A364915(), (n, u, v) -> u.subtract(v));
  }
}
