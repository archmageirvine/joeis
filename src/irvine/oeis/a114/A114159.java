package irvine.oeis.a114;

import irvine.oeis.a113.A113389;
import irvine.oeis.triangle.Inverse;

/**
 * A114159 Triangle, read by rows, equal to the matrix inverse of R=A113389.
 * @author Gregory Morse
 */
public class A114159 extends Inverse {

  /** Construct the sequence. */
  public A114159() {
    super(new A113389());
  }
}
