package irvine.oeis.a231;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A231718 Positions of ones in A231717.
 * @author Gregory Morse
 */
public class A231718 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A231718() {
    super(1, 0, new A231717(), Z::isOne);
  }
}
