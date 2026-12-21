package irvine.oeis.a127;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A127155 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k long ascents and long descents. A long ascent (descent) in a Dyck path is a maximal sequence of at least 2 consecutive up (down) steps.
 * @author Gregory Morse
 */
public class A127155 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A127155() {
    super(0, 0, 2, n -> 2 * (n / 2), (x, y, r, s) -> r == s ? 1 : 0);
  }
}
