package irvine.oeis.a114;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A114506 Triangle read by rows: T(n,k) is number of Dyck paths of semilength n having k ascents of length 3 (0&lt;=k&lt;=floor(n/3)). Also number of ordered trees with n edges that have k vertices of outdegree 3.
 * @author Gregory Morse
 */
public class A114506 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A114506() {
    super(0, 0, 4, n -> n / 3, (x, y, r, s) -> r == 3 && s < 0 ? 1 : 0);
  }
}
