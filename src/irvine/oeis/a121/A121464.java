package irvine.oeis.a121;

import irvine.oeis.base.NondecreasingDyckPathTriangle;

/**
 * A121464 Triangle read by rows: T(n,k) is the number of nondecreasing Dyck paths of semilength n, having k triangles (0&lt;=k&lt;=n). A triangle in a Dyck path is a subpath of the form U^h D^h, starting at the x-axis; here U=(1,1), D=(1,-1), h being the height of the triangle.
 * @author Gregory Morse
 */
public class A121464 extends NondecreasingDyckPathTriangle {

  /** Construct the sequence. */
  public A121464() {
    super(0, 1, Statistic.TRIANGLES);
  }
}
