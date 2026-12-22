package irvine.oeis.a325;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A325186 Heinz numbers of integer partitions whose Young diagram has last part of its origin-to-boundary partition equal to 2.
 * @author Gregory Morse
 */
public class A325186 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A325186() {
    super(1, new A325184(), Z.TWO::equals);
  }
}
