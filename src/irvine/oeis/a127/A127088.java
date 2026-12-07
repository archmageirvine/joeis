package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnPowerRootSequence;

/**
 * A127088 Convolution cube-root of column 2 (A127085) of triangle A127082.
 * @author Gregory Morse
 */
public class A127088 extends ColumnPowerRootSequence {

  /** Construct the sequence. */
  public A127088() {
    super(new A127082(), 2, false);
  }
}
