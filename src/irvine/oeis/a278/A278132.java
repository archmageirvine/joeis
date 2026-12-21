package irvine.oeis.a278;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A278132 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having height k (n&gt;=2, 1&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A278132 extends BargraphTriangle {

  /** Construct the sequence. */
  public A278132() {
    super(2, 1, (s, t, h, n, k) -> Math.max(h, k));
  }
}
