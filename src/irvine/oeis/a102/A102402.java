package irvine.oeis.a102;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A102402 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n having k ascents of length 2.
 * @author Gregory Morse
 */
public class A102402 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A102402() {
    super(0, 0, 3, n -> n / 2, (x, y, r, s) -> r == 2 && s < 0 ? 1 : 0);
  }
}
