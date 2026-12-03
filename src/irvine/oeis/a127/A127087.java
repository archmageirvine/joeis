package irvine.oeis.a127;

import irvine.oeis.triangle.ColumnPowerRootSequence;

/**
 * A127087 Convolution square-root of column 1 (A127084) of triangle A127082.
 * @author Gregory Morse
 */
public class A127087 extends ColumnPowerRootSequence {

  /** Construct the sequence. */
  public A127087() {
    super(new A127082(), 1, false);
  }
}
