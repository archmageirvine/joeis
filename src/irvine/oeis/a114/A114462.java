package irvine.oeis.a114;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A114462 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k ascents of length 2 starting at an even level (0&lt;=k&lt;=floor(n/2)).
 * @author Gregory Morse
 */
public class A114462 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A114462() {
    super(0, 0, 3, n -> n / 2, (x, y, r, s) -> r == 2 && s < 0 && (y & 1) == 0 ? 1 : 0);
  }
}
