package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A255060 Positions n where A255054(n) is even.
 * @author Gregory Morse
 */
public class A255060 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A255060() {
    super(1, 0, new A255054(), Z::isEven);
  }
}
