package irvine.oeis.a121;

import irvine.oeis.triangle.Inverse;

/**
 * A121441 Matrix inverse of triangle A121336, where A121336(n,k) = C( n*(n+1)/2 + n-k + 2, n-k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A121441 extends Inverse {

  /** Construct the sequence. */
  public A121441() {
    super(0, new A121336());
  }
}
