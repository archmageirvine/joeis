package irvine.oeis.a121;

import irvine.oeis.triangle.Inverse;

/**
 * A121439 Matrix inverse of triangle A121334, where A121334(n,k) = C( n*(n+1)/2 + n-k, n-k) for n&gt;=k&gt;=0.
 * @author Gregory Morse
 */
public class A121439 extends Inverse {

  /** Construct the sequence. */
  public A121439() {
    super(0, new A121334());
  }
}
