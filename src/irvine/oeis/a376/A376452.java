package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A376452 Positions of numbers in A376450 that end in 0.
 * @author Gregory Morse
 */
public class A376452 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376452() {
    super(1, 0, new A376450(), Z::isEven);
  }
}
