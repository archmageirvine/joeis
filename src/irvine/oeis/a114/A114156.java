package irvine.oeis.a114;

import irvine.oeis.a113.A113370;
import irvine.oeis.triangle.Inverse;

/**
 * A114156 Triangle, read by rows, equal to the matrix inverse of P=A113370.
 * @author Gregory Morse
 */
public class A114156 extends Inverse {

  /** Construct the sequence. */
  public A114156() {
    super(new A113370());
  }
}
