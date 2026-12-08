package irvine.oeis.a280;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A280693 Numbers n such that A003961(n) = A250469(n).
 * @author Gregory Morse
 */
public class A280693 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A280693() {
    super(1, 1, new A280692(), Z.ZERO);
  }
}
