package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273897 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having abscissa of first descent k (n&gt;=2, 1&lt;=k&lt;=n-1).
 * @author Gregory Morse
 */
public class A273897 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273897() {
    super(2, 1, (s, t, h, n, k) -> k == 0 && t == Step.DOWN ? n - h : k);
  }
}
