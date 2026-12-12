package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121467 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and area k (n&gt;=1, k&gt;=1).
 * @author Gregory Morse
 */
public class A121467 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121467() {
    super(1, 1, Statistic.AREA);
  }
}
