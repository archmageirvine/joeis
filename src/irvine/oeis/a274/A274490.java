package irvine.oeis.a274;

import irvine.oeis.triangle.BargraphTriangle;

/**
 * A274490 Triangle read by rows: T(n,k) is the number of bargraphs of semiperimeter n starting with k columns of length 1 (n&gt;=2, k&gt;=0).
 * @author Gregory Morse
 */
public class A274490 extends BargraphTriangle {

  /** Construct the sequence. */
  public A274490() {
    super(2, 0, (s, t, h, n, k) -> k == n - 1 && h == 1 && t != Step.UP && t != Step.DOWN ? k + 1 : k);
  }
}
