package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121522 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n and having k up steps starting at an even level (1&lt;=k&lt;=n). A nondecreasing Dyck path is a Dyck path for which the sequence of the altitudes of the valleys is nondecreasing.
 * @author Gregory Morse
 */
public class A121522 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121522() {
    super(1, 1, Statistic.EVEN_UPS);
  }
}
