package irvine.oeis.a126;

import irvine.oeis.triangle.PreviousRowPowerTriangle;

/**
 * A126465 Triangle T, read by rows, where row n equals row (n-1) of matrix power T^(n(n+1)/2) concatenated with a trailing '1', for n&gt;0, with T(0,0) = 1.
 * trailing '1', for n&gt;0, with T(0,0) = 1.
 * @author Gregory Morse
 */
public class A126465 extends PreviousRowPowerTriangle {

  /** Construct the sequence. */
  public A126465() {
    super(n -> (long) n * (n + 1L) / 2, false, false);
  }
}
