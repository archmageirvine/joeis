package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A325185 Heinz numbers of integer partitions such that the upper-left square of the Young diagram has strictly greater graph-distance from the lower-right boundary than any other square.
 * @author Gregory Morse
 */
public class A325185 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A325185() {
    super(1, new A325184(), Z.ONE::equals);
  }
}
