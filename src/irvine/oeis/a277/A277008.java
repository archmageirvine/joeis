package irvine.oeis.a277;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A277008 Numbers k such that in the binary expansion of k no run of 1-bits is longer than 1 + the total number of 0-bits anywhere to the right of that run.
 * @author Gregory Morse
 */
public class A277008 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A277008() {
    super(0, 0, new A277007(), Z.ZERO);
  }
}
