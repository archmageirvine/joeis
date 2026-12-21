package irvine.oeis.a129;

import irvine.oeis.base.WeightedDyckPathTriangle;

/**
 * A129183 Triangle read by rows: T(n,k) is the number of Dyck paths of semilength n such that the sum of the height of the peaks is k (n&gt;=0; n&lt;=k&lt;=floor((n+1)^2/4)).
 * @author Gregory Morse
 */
public class A129183 extends WeightedDyckPathTriangle {

  /** Construct the sequence. */
  public A129183() {
    super(0, 0, 1, n -> (n + 1) * (n + 1) / 4, (x, y, r, s) -> r > 0 && s < 0 ? y : 0);
  }
}
