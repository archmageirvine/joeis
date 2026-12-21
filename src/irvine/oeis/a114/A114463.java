package irvine.oeis.a114;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A114463 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k ascents of length 2 starting at an odd level (0&lt;=k&lt;=floor(n/2)-1 for n&gt;=2; k=0 for n=0,1).
 * @author Gregory Morse
 */
public class A114463 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A114463() {
    super(0, 0, 3, n -> Math.max(0, n / 2 - 1), (x, y, r, s) -> r == 2 && s < 0 && (y & 1) == 1 ? 1 : 0);
  }
}
