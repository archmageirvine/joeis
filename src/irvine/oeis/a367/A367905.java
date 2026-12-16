package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367905 Number of ways to choose a sequence of different binary indices, one of each binary index of n.
 * @author Gregory Morse
 */
public class A367905 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367905() {
    super(Family::representatives);
  }
}
