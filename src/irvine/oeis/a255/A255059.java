package irvine.oeis.a255;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A255059 Positions n where A255054(n) is odd.
 * @author Gregory Morse
 */
public class A255059 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A255059() {
    super(0, new A255054(), Z::isOdd);
  }
}
