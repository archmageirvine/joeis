package irvine.oeis.a227;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A227543 Triangle defined by g.f. A(x,q) such that: A(x,q) = 1 + x*A(q*x,q)*A(x,q), as read by terms k=0..n*(n-1)/2 in rows n&gt;=0.
 * @author Gregory Morse
 */
public class A227543 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A227543() {
    super(0, 0, 1, n -> n * (n - 1) / 2, (x, y, r, s) -> s < 0 ? y - 1 : 0);
  }
}
