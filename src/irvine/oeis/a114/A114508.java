package irvine.oeis.a114;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A114508 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n and having k ascents of length 4 (0&lt;=k&lt;=floor(n/4)). Also number of ordered trees with n edges which have k vertices of outdegree 4.
 * @author Gregory Morse
 */
public class A114508 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A114508() {
    super(0, 0, 5, n -> n / 4, (x, y, r, s) -> r == 4 && s < 0 ? 1 : 0);
  }
}
