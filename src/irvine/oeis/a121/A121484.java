package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121484 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n, having k peaks at even level (n&gt;=1,0&lt;=k&lt;=n-1). A nondecreasing Dyck path is a Dyck path for which the sequence of the altitudes of the valleys is nondecreasing.
 * @author Gregory Morse
 */
public class A121484 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121484() {
    super(1, 1, Statistic.EVEN_PEAKS);
  }
}
