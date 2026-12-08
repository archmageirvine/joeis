package irvine.oeis.a235;

import irvine.math.z.Z;

/**
 * A235999 Triangle read by rows: T(n,k) = 2^k*A235998(n,k), n&gt;=1, k&gt;=1.
 * @author Gregory Morse
 */
public class A235999 extends A235998 {

  /** Construct the sequence. */
  public A235999() {
    super();
  }

  @Override
  public Z triangleElement(final int n, final int k) {
    return super.triangleElement(n, k).shiftLeft(k);
  }
}
