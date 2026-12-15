package irvine.oeis.a367;

import irvine.oeis.BinarySetSystemSequence;

/**
 * A367905
 * @author Gregory Morse
 */
public class A367905 extends BinarySetSystemSequence {

  /** Construct the sequence. */
  public A367905() {
    super(Family::representatives);
  }
}
