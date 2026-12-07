package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnPowerRootSequence;

/**
 * A127133 Self-convolution 4th root of column 3 (A127130) of triangle A127126.
 * @author Gregory Morse
 */
public class A127133 extends ColumnPowerRootSequence {

  /** Construct the sequence. */
  public A127133() {
    super(new A127126(), 3, true);
  }
}
