package irvine.oeis.a328;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A328083 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and height k (1&lt;=k&lt;=n).
 * @author Gregory Morse
 */
public class A328083 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A328083() {
    super(1, 1, Statistic.HEIGHT);
  }
}
