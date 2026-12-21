package irvine.oeis.a129;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A129182 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n such that the area between the x-axis and the path is k (n&gt;=0; 0&lt;=k&lt;=n^2).
 * @author Gregory Morse
 */
public class A129182 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A129182() {
    super(0, 0, 1, n -> n * n, (x, y, r, s) -> s < 0 ? 2 * y - 1 : 0);
  }
}
