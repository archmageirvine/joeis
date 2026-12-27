package irvine.oeis.a376;

import irvine.math.z.Z;
import irvine.oeis.FilterPositionSequence;

/**
 * A376453 Positions of numbers in A376450 that end in 1.
 * @author Gregory Morse
 */
public class A376453 extends FilterPositionSequence {

  /** Construct the sequence. */
  public A376453() {
    super(1, 0, new A376450(), Z::isOdd);
  }
}
