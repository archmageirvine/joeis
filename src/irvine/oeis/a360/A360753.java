package irvine.oeis.a360;

import irvine.oeis.triangle.Inverse;

/**
 * A360753 Matrix inverse of A360657.
 * @author Gregory Morse
 */
public class A360753 extends Inverse {

  /** Construct the sequence. */
  public A360753() {
    super(0, new A360657());
  }
}
