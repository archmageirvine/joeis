package irvine.oeis.a273;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A273342 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n having length of first column k (n&gt;=2, k&gt;=1).
 * @author Gregory Morse
 */
public class A273342 extends BargraphTriangle {

  /** Construct the sequence. */
  public A273342() {
    super(2, 1, (s, t, h, n, k) -> k == 0 && t != Step.UP ? h : k);
  }
}
