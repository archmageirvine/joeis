package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnPowerRootSequence;

/**
 * A127132 Self-convolution cube-root of column 2 (A127129) of triangle A127126.
 * @author Gregory Morse
 */
public class A127132 extends ColumnPowerRootSequence {

  /** Construct the sequence. */
  public A127132() {
    super(new A127126(), 2, true);
  }
}
