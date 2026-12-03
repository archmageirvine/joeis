package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnPowerRootSequence;

/**
 * A127089 Convolution 4th root of column 3 (A127086) of triangle A127082.
 * @author Gregory Morse
 */
public class A127089 extends ColumnPowerRootSequence {

  /** Construct the sequence. */
  public A127089() {
    super(new A127082(), 3, false);
  }
}
