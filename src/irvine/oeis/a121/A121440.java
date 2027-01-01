package irvine.oeis.a121;

import irvine.oeis.triangle.Inverse;

/**
 * A121440 Matrix inverse of triangle A121335, where A121335(n,k) = C( n*(n+1)/2 + n-k + 1, n-k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A121440 extends Inverse {

  /** Construct the sequence. */
  public A121440() {
    super(0, new A121335());
  }
}
