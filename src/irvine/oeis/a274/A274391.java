package irvine.oeis.a274;

import irvine.math.z.Z;

/**
 * A274391 Square array A(n,k), n&gt;=0, k&gt;=0, read by antidiagonals upwards, where A(n,k) = k! * [x^k] W_n(x) and W_n(x) = W_{n-1}(x)^W_n(x), with W_0(x) = exp(x).
 * @author Gregory Morse
 */
public class A274391 extends A274390 {

  @Override
  protected Z initial(final int k) {
    return Z.ONE;
  }

  @Override
  protected int degree(final int k) {
    return k;
  }
}
