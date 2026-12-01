package irvine.oeis.a114;

import irvine.oeis.a113.A113381;
import irvine.oeis.triangle.Inverse;

/**
 * A114158 Triangle, read by rows, equal to the matrix inverse of Q=A113381.
 * @author Gregory Morse
 */
public class A114158 extends Inverse {

  /** Construct the sequence. */
  public A114158() {
    super(new A113381());
  }
}
