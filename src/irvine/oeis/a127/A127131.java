package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnPowerRootSequence;

/**
 * A127131 Self-convolution square-root of column 1 (A127128) of triangle A127126.
 * @author Gregory Morse
 */
public class A127131 extends ColumnPowerRootSequence {

  /** Construct the sequence. */
  public A127131() {
    super(new A127126(), 1, true);
  }
}
